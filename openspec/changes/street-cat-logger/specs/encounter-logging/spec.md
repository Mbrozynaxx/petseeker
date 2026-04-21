## ADDED Requirements

### Requirement: Create encounter
The system SHALL allow users to create a new encounter for an existing cat with timestamp, location, observation notes, and photos.

#### Scenario: Create basic encounter
- **WHEN** user selects a cat and submits an encounter with only timestamp
- **THEN** system creates the encounter with current timestamp

#### Scenario: Create encounter with notes
- **WHEN** user submits an encounter with observation notes
- **THEN** system saves the encounter with the provided notes

#### Scenario: Create encounter with location
- **WHEN** user submits an encounter with location coordinates
- **THEN** system saves the encounter with latitude and longitude

#### Scenario: Create encounter with photos
- **WHEN** user submits an encounter with one or more photos
- **THEN** system uploads all photos and associates them with the encounter

### Requirement: View encounter details
The system SHALL display encounter information including timestamp, location, notes, and photos.

#### Scenario: View encounter with all data
- **WHEN** user opens an encounter that has location, notes, and photos
- **THEN** system displays all encounter information including a map preview

#### Scenario: View encounter without location
- **WHEN** user opens an encounter that has no location data
- **THEN** system displays encounter information without map preview

### Requirement: Update encounter
The system SHALL allow users to update encounter information including notes, location, and photos.

#### Scenario: Update encounter notes
- **WHEN** user modifies the observation notes and saves
- **THEN** system updates the encounter with new notes

#### Scenario: Add photos to encounter
- **WHEN** user uploads additional photos to an existing encounter
- **THEN** system adds the new photos to the encounter

#### Scenario: Update location
- **WHEN** user changes the location coordinates
- **THEN** system updates the encounter location

### Requirement: Delete encounter
The system SHALL allow users to delete an encounter and all associated photos.

#### Scenario: Delete encounter
- **WHEN** user confirms deletion of an encounter
- **THEN** system deletes the encounter and all associated photos

#### Scenario: Cancel deletion
- **WHEN** user cancels the deletion confirmation
- **THEN** system preserves the encounter without changes

### Requirement: List encounters for cat
The system SHALL display all encounters for a specific cat ordered by most recent first.

#### Scenario: List encounters with photos
- **WHEN** user views a cat's encounter list
- **THEN** system displays encounters with thumbnail preview of first photo, timestamp, and location

#### Scenario: List with no encounters
- **WHEN** user views encounters for a cat with no encounters
- **THEN** system displays empty state with option to create first encounter

### Requirement: Quick encounter logging
The system SHALL provide a streamlined flow for logging encounters while in the field.

#### Scenario: Quick log from cat profile
- **WHEN** user taps "Log Encounter" from cat profile
- **THEN** system pre-fills encounter form with current timestamp and captured location

#### Scenario: Quick log with photo first
- **WHEN** user takes a photo before selecting a cat
- **THEN** system allows selecting existing cat or creating new cat for the encounter
