## ADDED Requirements

### Requirement: Capture location automatically
The system SHALL attempt to capture the user's current location when creating an encounter.

#### Scenario: Capture location with permission
- **WHEN** user creates an encounter and location permission is granted
- **THEN** system captures current latitude and longitude coordinates

#### Scenario: Handle permission denied
- **WHEN** user denies location permission
- **THEN** system allows encounter creation without location data

#### Scenario: Handle location timeout
- **WHEN** location capture times out after 10 seconds
- **THEN** system allows encounter creation without location data

### Requirement: Manual location entry
The system SHALL allow users to manually enter or adjust location coordinates.

#### Scenario: Enter location manually
- **WHEN** user enters latitude and longitude manually
- **THEN** system validates and saves the coordinates with the encounter

#### Scenario: Adjust captured location
- **WHEN** user modifies auto-captured location coordinates
- **THEN** system updates the encounter with adjusted coordinates

### Requirement: Display location on map
The system SHALL display encounter locations on a map when viewing encounter details.

#### Scenario: Display single encounter location
- **WHEN** user views an encounter that has location data
- **THEN** system displays a map with a marker at the encounter location

#### Scenario: Display without location
- **WHEN** user views an encounter without location data
- **THEN** system hides the map component

### Requirement: View all encounters on map
The system SHALL provide a map view showing all encounters for a cat.

#### Scenario: Display multiple encounters on map
- **WHEN** user views map for a cat with multiple encounters
- **THEN** system displays markers for all encounters with location data

#### Scenario: Tap marker to view encounter
- **WHEN** user taps a marker on the map
- **THEN** system navigates to the encounter detail view

### Requirement: Location accuracy indicator
The system SHALL capture and display location accuracy information.

#### Scenario: Capture accuracy with location
- **WHEN** system captures location coordinates
- **THEN** system also stores the accuracy estimate in meters

#### Scenario: Display accuracy warning
- **WHEN** location accuracy is worse than 100 meters
- **THEN** system displays a warning that location may be imprecise

### Requirement: Request location permission
The system SHALL properly request and handle location permissions.

#### Scenario: First-time permission request
- **WHEN** user creates first encounter
- **THEN** system displays permission explanation before requesting location access

#### Scenario: Permanent denial
- **WHEN** user has permanently denied location permission
- **THEN** system displays instructions to enable in device settings

### Requirement: Validate location coordinates
The system SHALL validate location coordinates for correctness.

#### Scenario: Validate coordinate range
- **WHEN** user enters manual coordinates
- **THEN** system validates latitude is between -90 and 90, longitude between -180 and 180

#### Scenario: Reject invalid coordinates
- **WHEN** user enters invalid coordinates
- **THEN** system displays error message and prevents saving
