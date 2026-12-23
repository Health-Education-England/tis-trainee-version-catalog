# Changelog

All notable changes to this project will be documented in this file. See [commit-and-tag-version](https://github.com/absolute-version/commit-and-tag-version) for commit guidelines.

## [0.1.0](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.13...v0.1.0) (2026-12-23)

### ⚠ BREAKING CHANGES

* Removed the Mongock and AWS X-Ray catalog dependencies
  and their associated bundles, these will soon reach end of support/life.
  Mongock is replaced by Flamingock, X-Ray has no current replacement
  available in this catalog.

  See individual dependency migration guides for full migration steps.

  [TIS21-9343](https://github.com/Health-Education-England/tis-trainee-version-catalog/issues/9343)
  [TIS21-9692](https://github.com/Health-Education-England/tis-trainee-version-catalog/issues/9692)

### Features

* upgrade to Spring Boot 4 ([9ad0862](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/9ad0862df072d7cc68d686388936a74714ea52b0)), references [TIS21-9343](https://github.com/Health-Education-England/tis-trainee-version-catalog/issues/9343) [TIS21-9692](https://github.com/Health-Education-England/tis-trainee-version-catalog/issues/9692)

## [0.0.13](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.12...v0.0.13) (2026-12-04)

### Features

* add Flamingock dependencies ([8706479](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/870647956840814afa29f52b4178651cf3875ee0)), references [TIS21-9342](https://github.com/Health-Education-England/tis-trainee-version-catalog/issues/9342) [TIS21-9482](https://github.com/Health-Education-England/tis-trainee-version-catalog/issues/9482)

## [0.0.12](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.11...v0.0.12) (2026-11-10)

## [0.0.11](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.10...v0.0.11) (2026-05-08)

## [0.0.10](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.9...v0.0.10) (2026-02-17)

## [0.0.9](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.8...v0.0.9) (2025-11-03)

## [0.0.8](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.7...v0.0.8) (2025-07-30)


### Features

* xray bundle for instrumentation ([bb08cc4](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/bb08cc4be98bd87825ab8d2eaea7075a27fac3fb))


### Miscellaneous

* **release:** 0.0.8 ([697b340](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/697b34077d26fa9391d6001eef434e03bf3688b6))

## [0.0.8](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.7...v0.0.8) (2025-07-30)


### Features

* xray bundle for instrumentation ([bb08cc4](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/bb08cc4be98bd87825ab8d2eaea7075a27fac3fb))

## [0.0.7](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.6...v0.0.7) (2025-07-24)


### Features

* add a bundle for Shedlock on Mongo ([381d179](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/381d179b047cf9ce31d59979ca352c777584ed13))
* add SVG support to the PDF publishing bundle ([fdc0699](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/fdc06990dadda9d1028292e95da7aa94427d903c))

## [0.0.6](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.5...v0.0.6) (2025-04-24)


### Bug Fixes

* **deps:** replace OpenHtmlToPdf ([07cbeae](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/07cbeae7ff2cdb6aeca3fc33929a59f9e6a89caa))

## [0.0.5](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.4...v0.0.5) (2025-01-28)


### Miscellaneous

* **deps:** upgrade to supported AWS/Azure versions (#16) ([89c6698](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/89c6698776655104c2930020c438a6564a752589))

## [0.0.4](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.3...v0.0.4) (2025-01-27)


### Miscellaneous

* **deps:** upgrade Sentry and XRay minor version (#15) ([0c716e4](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/0c716e4bada88f0abee48689ec0a2e3385f45515))

## [0.0.3](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.2...v0.0.3) (2025-01-24)


### Miscellaneous

* **deps:** upgrade all to latest patch versions (#12) ([cd3daaa](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/cd3daaae1ecf10805bd494a028e716cd82a18450))

## [0.0.2](https://github.com/Health-Education-England/tis-trainee-version-catalog/compare/v0.0.1...v0.0.2) (2025-01-22)


### Bug Fixes

* correct artifact for `mapstruct-processor` ([4f58d4a](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/4f58d4a2af3a5f6d632a5ecf6872c2d09fe15099))

## 0.0.1 (2025-01-21)


### Features

* initial version catalog and build script ([0e8aa97](https://github.com/Health-Education-England/tis-trainee-version-catalog/commit/0e8aa97bb87e4f9ff222c4c1236421e758204407))
