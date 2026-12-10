# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project uses [Calendar Versioning](https://calver.org/) in the form
YYYY.0M.0D.

## 2026.12.09

### Added

- **Part 6 — Finishing Touches:** Added 16 JUnit 4 tests covering the kernel,
  Standard methods, and secondary methods. Added `WalkingAlertDemo` to show how
  the monitor gives live alerts and `WarningDistanceDemo` to compare three
  warning distances using the same parking sensor readings.
- **Part 5 — Kernel Implementation:** Implemented `SafetyMonitor1` using an
  `ArrayList` of readings. Each reading keeps its timestamp and distance
  together. Implemented the kernel methods along with `newInstance`, `clear`,
  and `transferFrom`.
- **Part 4 — Abstract Class:** Implemented `isTooClose`, `isApproachingFast`,
  and `secondsNearby` in `SafetyMonitorSecondary` using the kernel methods.
  Added `toString`, `equals`, and `hashCode` based on the warning distance and
  the ordered reading history.
- **Part 3 — Component Interfaces:** Created `SafetyMonitorKernel` for recording
  and retrieving readings and setting the warning distance. Created the
  `SafetyMonitor` interface for checking proximity, approach speed, and time
  spent nearby. Documented the contracts for both interfaces.
- **Part 2 — Proof of Concept:** Built a Java prototype with a `main` method
  that follows one object as it approaches, stays nearby, and moves away.
- **Part 1 — Component Brainstorming:** Designed `SafetyMonitor` for tracking
  nearby objects, `CommuteLog` for comparing trip times, and
  `MaintenanceSchedule` for tracking mileage-based service reminders.

### Updated

- Updated the README with links to both demos and instructions for running the
  examples and JUnit tests.
- Defined nearby time as the time between the first and last readings in the
  latest consecutive group within the current warning distance. A single
  nearby reading counts as zero seconds.

### Fixed

- Fixed broken links

### Removed

- Disabled AI features globally

## [2025.08.21]

### Removed

- Disabled an aspect of the coderunner extension

## [2024.12.30]

### Added

- Added table-based rubrics to all 6 parts of the project

### Updated

- Updated gitignore to exclude more files

### Fixed

- Fixed image markdown in the interfaces document

## [2024.08.07]

### Added

- Added `/bin` to `.gitignore`, so binaries are no longer committed
- Added the TODO tree extensions to `extensions.json`
- Added the `todo-tree.general.showActivityBarBadge` setting to `settings.json`
- Added the `todo-tree.tree.showCountsInTree` setting to `settings.json`
- Added the VSCode PDF extension to `extensions.json`
- Added `java.debug.settings.vmArgs` setting to enable assertions (i.e., `-ea`)
- Added information about making branches to all parts of the project
- Added information about how to update the CHANGELOG to every part of the
  project
- Added information about how to make a pull request to every part of the
  project

### Changed

- Updated `settings.json` to format document on save using `editor.formatOnSave`
  setting
- Updated `settings.json` to exclude certain files from markdown to PDF
  generation using `markdown-pdf.convertOnSaveExclude` setting
- Updated `settings.json` to use latest `java.cleanup.actions` setting
- Updated `settings.json` to automatically choose line endings using `files.eol`
  setting
- Updated `settings.json` to organize imports automatically on save using the
  `editor.codeActionsOnSave` and `source.organizeImports` settings
- Changed the component brainstorming assignment to ask a few clarifying
  questions
- Changed the component brainstorming example from `Point3D` to `NaturalNumber`
  to avoid the getter/setter trend
- Updated assignment feedback sections to include a link to a survey that
  I'll actually review
- Updated README to include step about using template repo
- Updated part 3 rubric to include a hierarchy diagram
- Updated part 6 rubric to account for overall polish

### Fixed

- Fixed issue where checkstyle paths would not work on MacOS

### Removed

- Removed `java.saveActions.organizeImports` setting from `settings.json`
- Removed references to `Point3D` completely

## [2024.01.07]

### Added

- Added a list of extensions to capture the ideal student experience
- Added PDFs to the `.gitignore`
- Added the OSU checkstyle config file
- Added the OSU formatter config file
- Added a `settings.json` file to customize the student experience
- Created a README at the root to explain how to use the template repo
- Created initial drafts of the six portfolio assessments
- Added READMEs to key folders like `test` and `lib` to explain their purpose

[unreleased]: https://github.com/jrg94/portfolio-project/compare/v2026.07.06...HEAD
[2026.07.06]: https://github.com/jrg94/portfolio-project/compare/v2026.01.07...v2026.07.06
[2026.01.07]: https://github.com/jrg94/portfolio-project/compare/v2025.08.21...v2026.01.07
[2025.08.21]: https://github.com/jrg94/portfolio-project/compare/v2024.12.30...v2025.08.21
[2024.12.30]: https://github.com/jrg94/portfolio-project/compare/v2024.08.07...v2024.12.30
[2024.08.07]: https://github.com/jrg94/portfolio-project/compare/v2024.01.07...v2024.08.07
[2024.01.07]: https://github.com/jrg94/portfolio-project/releases/tag/v2024.01.07
