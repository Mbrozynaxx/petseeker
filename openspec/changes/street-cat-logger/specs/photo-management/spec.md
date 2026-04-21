## ADDED Requirements

### Requirement: Upload photo
The system SHALL allow users to upload photos from device camera or gallery.

#### Scenario: Upload from camera
- **WHEN** user captures a photo using device camera
- **THEN** system uploads the photo and generates a thumbnail

#### Scenario: Upload from gallery
- **WHEN** user selects a photo from device gallery
- **THEN** system uploads the photo and generates a thumbnail

#### Scenario: Upload multiple photos
- **WHEN** user selects multiple photos
- **THEN** system uploads all photos in sequence

### Requirement: Compress photos
The system SHALL automatically compress photos on upload to reduce storage and bandwidth requirements.

#### Scenario: Compress large photo
- **WHEN** user uploads a photo larger than 2MB
- **THEN** system compresses the photo to reduce file size while maintaining acceptable quality

#### Scenario: Skip compression for small photo
- **WHEN** user uploads a photo smaller than 500KB
- **THEN** system may store the original without compression

### Requirement: Generate thumbnails
The system SHALL automatically generate thumbnail versions of photos for list views and previews.

#### Scenario: Generate thumbnail on upload
- **WHEN** photo upload completes
- **THEN** system generates a thumbnail image at 200x200 pixels

### Requirement: Display photos
The system SHALL display photos in appropriate sizes based on context.

#### Scenario: Display thumbnail in list
- **WHEN** user views encounter list or cat list
- **THEN** system displays thumbnail versions of photos

#### Scenario: Display full size in detail view
- **WHEN** user views encounter details or cat profile
- **THEN** system displays full-size photos

#### Scenario: View photo fullscreen
- **WHEN** user taps on a photo
- **THEN** system displays the photo in fullscreen mode with zoom capability

### Requirement: Delete photo
The system SHALL allow users to delete individual photos from encounters or cat profiles.

#### Scenario: Delete encounter photo
- **WHEN** user deletes a photo from an encounter
- **THEN** system removes the photo file and database reference

#### Scenario: Delete profile photo
- **WHEN** user removes a cat's profile photo
- **THEN** system removes the photo file, database reference, and displays placeholder

### Requirement: Handle upload failures
The system SHALL gracefully handle photo upload failures and allow retry.

#### Scenario: Retry failed upload
- **WHEN** photo upload fails due to network error
- **THEN** system displays error message and provides retry option

#### Scenario: Queue uploads for background sync
- **WHEN** user is offline and uploads photos
- **THEN** system queues photos for upload when connection is restored

### Requirement: Photo storage limits
The system SHALL enforce reasonable limits on photo file sizes and quantities.

#### Scenario: Reject oversized photo
- **WHEN** user attempts to upload a photo larger than 10MB
- **THEN** system displays error message and rejects the upload

#### Scenario: Warn on storage usage
- **WHEN** total photo storage exceeds 1GB
- **THEN** system displays warning about storage usage
