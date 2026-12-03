package uk.nhs.tis.trainee.versioncatalog.migration;

import static io.flamingock.internal.common.core.response.data.ChangeStatus.ALREADY_APPLIED;
import static io.flamingock.internal.common.core.response.data.ChangeStatus.APPLIED;
import static io.flamingock.support.domain.AuditEntryDefinition.APPLIED;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import io.flamingock.internal.common.core.response.data.ChangeResult;
import io.flamingock.internal.common.core.response.data.ExecuteResponseData;
import io.flamingock.internal.common.core.response.data.StageResult;
import io.flamingock.internal.core.builder.AbstractChangeRunnerBuilder;
import io.flamingock.springboot.testsupport.FlamingockSpringBootTest;
import io.flamingock.springboot.testsupport.FlamingockSpringBootTestSupport;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import org.bson.Document;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.data.mongodb.core.MongoTemplate;
import uk.nhs.tis.trainee.versioncatalog.ContainerConfiguration;

/**
 * Tests that Flamingock runs Mongock change units and Flamingock changes as expected.
 */
@FlamingockSpringBootTest
@Import(ContainerConfiguration.class)
class DatabaseMigrationIntegrationTest {

  // The Flamingock test support requires Mongock change units to be identified by change ID.
  private static final String MONGOCK_001 = "mongockChangeUnit";

  @Autowired
  private FlamingockSpringBootTestSupport testSupport;

  @Autowired
  private AbstractChangeRunnerBuilder<?, ?> builderFromContext;

  @Autowired
  private MongoTemplate mongoTemplate;

  private AtomicReference<ExecuteResponseData> result;

  @BeforeEach
  void setUp() {
    mongoTemplate.getDb().drop();

    result = new AtomicReference<>();
    builderFromContext.setPipelineCompletedListener(event -> result.set(event.getResult()));
  }

  @Test
  void shouldApplyMigrations() {
    testSupport
      .givenBuilderFromContext()
      .whenRun()
      .thenExpectAuditFinalStateSequence(
        APPLIED(MONGOCK_001),
        APPLIED(_0001__FlamingockChange.class)
      )
      .verify();

    ExecuteResponseData responseData = result.get();
    assertThat("Unexpected result", responseData, notNullValue());

    assertThat("Unexpected total stage count.", responseData.getTotalStages(), is(3));
    assertThat("Unexpected total change count.", responseData.getTotalChanges(), is(3));
  }

  @ParameterizedTest
  @CsvSource(delimiter = '|', textBlock = """
    flamingock-system-stage | migration-mongock-to-flamingock-community
    flamingock-legacy-stage | mongockChangeUnit
    migration               | flamingock-change
    """)
  void shouldApplyMigration(String stageName, String changeId) {
    testSupport
      .givenBuilderFromContext()
      .whenRun()
      .thenExpectAuditFinalStateSequence(
        APPLIED(MONGOCK_001),
        APPLIED(_0001__FlamingockChange.class)
      )
      .verify();

    ExecuteResponseData responseData = result.get();
    assertThat("Unexpected result", responseData, notNullValue());

    StageResult stage = getStageResult(responseData, stageName);
    assertThat("Unexpected stage change count.", stage.getTotalChanges(), is(1));

    ChangeResult change = stage.getChanges().getFirst();
    assertThat("Unexpected change ID.", change.getChangeId(), is(changeId));
    assertThat("Unexpected change status", change.getStatus(), is(APPLIED));
  }

  @Test
  void shouldSkipAlreadyAppliedMigration() {
    testSupport
      .givenBuilderFromContext()
      .andExistingAudit(
        APPLIED(MONGOCK_001)
      )
      .whenRun()
      .thenExpectAuditFinalStateSequence(
        APPLIED(MONGOCK_001),
        APPLIED(_0001__FlamingockChange.class)
      )
      .verify();

    ExecuteResponseData responseData = result.get();
    assertThat("Unexpected result", responseData, notNullValue());

    StageResult legacyStage = getStageResult(responseData, "flamingock-legacy-stage");
    ChangeResult legacyChange = legacyStage.getChanges().getFirst();
    assertThat("Unexpected change status", legacyChange.getStatus(), is(ALREADY_APPLIED));
  }

  @Test
  void shouldSkipAlreadyAppliedLegacyMigration() {
    Document legacyEntry = new Document("executionId", "legacy-execution")
      .append("changeId", MONGOCK_001)
      .append("author", "tis-trainee-team")
      .append("timestamp", new Date())
      .append("state", "EXECUTED")
      .append("type", "EXECUTION")
      .append("changeLogClass", MongockChangeUnit.class.getName())
      .append("changeSetMethod", "migrate")
      .append("executionMillis", 1L)
      .append("executionHostname", "localhost")
      .append("systemChange", false);
    mongoTemplate.getCollection("mongockChangeLog").insertOne(legacyEntry);

    testSupport
      .givenBuilderFromContext()
      .whenRun()
      .thenExpectAuditFinalStateSequence(
        APPLIED(MONGOCK_001),
        APPLIED(_0001__FlamingockChange.class)
      )
      .verify();

    ExecuteResponseData responseData = result.get();
    assertThat("Unexpected result", responseData, notNullValue());

    StageResult legacyStage = getStageResult(responseData, "flamingock-legacy-stage");
    ChangeResult legacyChange = legacyStage.getChanges().getFirst();
    assertThat("Unexpected change ID.", legacyChange.getChangeId(), is(MONGOCK_001));
    assertThat("Unexpected change status", legacyChange.getStatus(), is(ALREADY_APPLIED));

    StageResult migrationStage = getStageResult(responseData, "migration");
    ChangeResult migrationChange = migrationStage.getChanges().getFirst();
    assertThat("Unexpected change ID.", migrationChange.getChangeId(), is("flamingock-change"));
    assertThat("Unexpected change status", migrationChange.getStatus(), is(APPLIED));
  }

  /**
   * Get the stage result for the given stage ID from the response data.
   *
   * @param responseData The response data containing the stage results.
   * @param stageId      The ID of the stage to retrieve.
   * @return The stage result for the given stage ID.
   * @throws IllegalStateException if no stage result is found for the given stage ID.
   */
  private StageResult getStageResult(ExecuteResponseData responseData, String stageId) {
    return responseData.getStages().stream()
      .filter(stageResult -> stageResult.getStageId().equals(stageId))
      .findFirst()
      .orElseThrow(
        () -> new IllegalStateException("No stage result found for stage ID: " + stageId));

  }
}
