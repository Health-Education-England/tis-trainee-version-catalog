package uk.nhs.tis.trainee.versioncatalog.migration;

import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;
import lombok.extern.slf4j.Slf4j;

/**
 * A Mongock change unit for testing purposes.
 */
@Slf4j
@ChangeUnit(id = "mongockChangeUnit", order = "001", author = "tis-trainee-team")
public class MongockChangeUnit {

  /**
   * Executes the migration logic for this change unit.
   */
  @Execution
  public void migrate() {
    log.info("Applying Mongock change unit");
  }

  /**
   * Rolls back the migration logic for this change unit.
   */
  @RollbackExecution
  public void rollback() {
    log.warn("Rolling back Mongock change unit");
  }
}
