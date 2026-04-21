## 1. Backend Setup

- [x] 1.1 Initialize Node.js project with package.json
- [x] 1.2 Set up TypeScript configuration for backend
- [x] 1.3 Create backend directory structure (routes, controllers, services, models)
- [x] 1.4 Install Express.js and core dependencies (express, cors, dotenv)
- [x] 1.5 Create .gitignore for Node.js and Android
- [x] 1.6 Set up environment configuration with .env file

## 2. Database Setup (PostgreSQL)

- [x] 2.1 Install PostgreSQL client library (pg)
- [x] 2.2 Create database connection module with connection pooling
- [x] 2.3 Create Cats table schema with UUID primary key
- [x] 2.4 Create Encounters table schema with foreign key to Cats
- [x] 2.5 Create Photos table schema with foreign keys to Cats and Encounters
- [x] 2.6 Add database indexes for performance (cat_id, encounter_id, created_at)
- [x] 2.7 Create database initialization script with schema setup
- [x] 2.8 Create database migration system for future schema changes

## 3. Backend API - Core Setup

- [x] 3.1 Create Express server with basic routing structure
- [x] 3.2 Set up error handling middleware
- [x] 3.3 Configure CORS for mobile app communication
- [x] 3.4 Set up request logging middleware (morgan)
- [x] 3.5 Create health check endpoint (/api/health)
- [x] 3.6 Add request validation middleware (express-validator)

## 4. Backend API - Cat Endpoints

- [x] 4.1 Implement POST /api/cats endpoint (create cat)
- [x] 4.2 Implement GET /api/cats endpoint (list all cats with pagination)
- [x] 4.3 Implement GET /api/cats/:id endpoint (get cat details)
- [x] 4.4 Implement PUT /api/cats/:id endpoint (update cat)
- [x] 4.5 Implement DELETE /api/cats/:id endpoint (delete cat with cascade)
- [x] 4.6 Implement GET /api/cats/search endpoint (search by name)
- [x] 4.7 Add input validation for cat endpoints

## 5. Backend API - Encounter Endpoints

- [x] 5.1 Implement POST /api/encounters endpoint (create encounter)
- [x] 5.2 Implement GET /api/encounters endpoint (list all encounters)
- [x] 5.3 Implement GET /api/cats/:id/encounters endpoint (list encounters for cat)
- [x] 5.4 Implement GET /api/encounters/:id endpoint (get encounter details)
- [x] 5.5 Implement PUT /api/encounters/:id endpoint (update encounter)
- [x] 5.6 Implement DELETE /api/encounters/:id endpoint (delete encounter)
- [x] 5.7 Add input validation for encounter endpoints

## 6. Backend API - Photo Management

- [x] 6.1 Create photos storage directory with proper permissions
- [x] 6.2 Install image processing library (sharp)
- [x] 6.3 Install multer for file upload handling
- [x] 6.4 Create photo compression function (resize to max 2000px)
- [x] 6.5 Create thumbnail generation function (200x200px)
- [x] 6.6 Implement POST /api/photos endpoint (upload photo with multipart/form-data)
- [x] 6.7 Implement GET /api/photos/:id endpoint (serve full-size photo)
- [x] 6.8 Implement GET /api/photos/:id/thumbnail endpoint (serve thumbnail)
- [x] 6.9 Implement DELETE /api/photos/:id endpoint (delete photo file and record)
- [x] 6.10 Add file size validation (reject > 10MB)
- [x] 6.11 Add file type validation (only jpg, png, webp)

## 7. Android Project Setup

- [x] 7.1 Create new Android project with Kotlin and minimum SDK 24 (Android 7.0)
- [x] 7.2 Configure build.gradle with required dependencies (Compose, Room, Retrofit, Coil)
- [x] 7.3 Set up project package structure (ui, data, domain, di)
- [x] 7.4 Configure Jetpack Compose with Material 3
- [x] 7.5 Set up Hilt for dependency injection
- [x] 7.6 Create application class and initialize dependencies
- [x] 7.7 Add required permissions to AndroidManifest (CAMERA, LOCATION, INTERNET)

## 8. Android Data Layer

- [x] 8.1 Create data models (Cat, Encounter, Photo) matching backend schema
- [x] 8.2 Set up Room database with entities for offline caching
- [x] 8.3 Create Room DAOs for Cats, Encounters, Photos
- [x] 8.4 Set up Retrofit service interface for API calls
- [x] 8.5 Create Repository pattern for data access (CatRepository, EncounterRepository)
- [x] 8.6 Implement offline-first data sync strategy
- [x] 8.7 Create NetworkBoundResource for cache + network pattern
- [x] 8.8 Add Coil for image loading with caching

## 9. Android UI - Navigation & Theme

- [x] 9.1 Integrate PetSeeker design system colors into Compose theme
- [x] 9.2 Create custom Color scheme using design system palette
- [x] 9.3 Set up Navigation component with bottom navigation
- [x] 9.4 Create main navigation graph (Cats, Map, Settings)
- [x] 9.5 Implement NavHost in MainActivity
- [x] 9.6 Create reusable UI components (buttons, cards, inputs)

## 10. Android UI - Cat Features

- [x] 10.1 Create CatListScreen with LazyColumn
- [x] 10.2 Create CatCard composable with profile photo thumbnail
- [x] 10.3 Create CatDetailScreen showing profile and encounters
- [x] 10.4 Create CatFormScreen for create/edit operations
- [x] 10.5 Implement photo picker for profile photo using PhotoPicker API
- [x] 10.6 Create placeholder image for cats without photos
- [x] 10.7 Implement search bar with filtering
- [x] 10.8 Create empty state composable for no cats
- [x] 10.9 Implement delete confirmation dialog
- [x] 10.10 Create ViewModels for Cat screens with StateFlow

## 11. Android UI - Encounter Features

- [x] 11.1 Create EncounterFormScreen with timestamp and notes fields
- [x] 11.2 Create EncounterListScreen showing encounters for a cat
- [x] 11.3 Create EncounterCard composable with photo thumbnails
- [x] 11.4 Create EncounterDetailScreen with full information
- [x] 11.5 Implement multi-photo picker for encounters
- [x] 11.6 Create quick-log FAB on CatDetailScreen
- [x] 11.7 Implement photo-first flow (take photo → select/create cat)
- [x] 11.8 Add DateTimePicker for encounter timestamp
- [x] 11.9 Create ViewModels for Encounter screens
- [x] 11.10 Implement delete confirmation dialog for encounters

## 12. Android UI - Photo Features

- [x] 12.1 Create PhotoGalleryScreen with grid layout
- [x] 12.2 Create fullscreen PhotoViewerScreen with zoom (using Zoomable)
- [x] 12.3 Implement photo upload with progress indicator
- [x] 12.4 Add photo compression before upload (reduce size for mobile network)
- [x] 12.5 Create photo deletion UI with confirmation
- [x] 12.6 Implement retry logic for failed uploads
- [x] 12.7 Show upload queue status in UI

## 13. Android - Location Features

- [x] 13.1 Create LocationService using FusedLocationProviderClient
- [x] 13.2 Implement location permission request flow with rationale
- [x] 13.3 Create manual location entry UI with coordinate validation
- [x] 13.4 Integrate Google Maps SDK for Android
- [x] 13.5 Create MapScreen showing all encounters for a cat
- [x] 13.6 Add map markers for encounter locations
- [x] 13.7 Implement marker click to navigate to encounter details
- [x] 13.8 Show location accuracy indicator on EncounterForm
- [x] 13.9 Handle location timeout and permission denied gracefully
- [x] 13.10 Create settings deeplink for permanent permission denial

## 14. Android - Offline & Sync

- [x] 14.1 Implement WorkManager for background photo uploads
- [x] 14.2 Create sync worker for pending data when online
- [x] 14.3 Add offline indicator in UI (connectivity status)
- [x] 14.4 Implement conflict resolution for offline edits
- [x] 14.5 Show sync status for pending uploads
- [x] 14.6 Cache images locally with size limits
- [x] 14.7 Implement data cleanup for old cached data

## 15. Android - UX Enhancements

- [x] 15.1 Add loading indicators for all async operations
- [x] 15.2 Create Snackbar notification system for feedback
- [x] 15.3 Implement form validation with error messages
- [x] 15.4 Add pull-to-refresh for lists
- [x] 15.5 Create smooth transitions between screens
- [x] 15.6 Implement swipe-to-delete for list items
- [x] 15.7 Add haptic feedback for important actions
- [x] 15.8 Implement proper back press handling

## 16. Backend Testing

- [x] 16.1 Write unit tests for API endpoints (Jest/Supertest)
- [x] 16.2 Write unit tests for photo processing functions
- [x] 16.3 Write integration tests for database operations
- [x] 16.4 Test photo upload with various file sizes and formats
- [x] 16.5 Test API error handling and validation
- [x] 16.6 Test pagination and search functionality

## 17. Android Testing

- [ ] 17.1 Write unit tests for ViewModels
- [ ] 17.2 Write unit tests for Repository classes
- [ ] 17.3 Write UI tests for main user flows (Compose Testing)
- [ ] 17.4 Test offline functionality and sync
- [ ] 17.5 Test photo upload and compression
- [ ] 17.6 Test location capture with mock location provider
- [ ] 17.7 Test form validation logic
- [ ] 17.8 Perform accessibility testing (TalkBack)

## 18. Render Deployment

- [x] 18.1 Create Render account and new web service
- [x] 18.2 Connect GitHub repository to Render
- [x] 18.3 Create PostgreSQL database on Render
- [x] 18.4 Configure environment variables on Render
- [x] 18.5 Set up build command and start command
- [x] 18.6 Configure persistent disk for photo storage
- [x] 18.7 Test deployment with health check endpoint
- [x] 18.8 Set up automatic deployments from main branch
- [x] 18.9 Configure custom domain (optional)
- [x] 18.10 Test API endpoints from Android app with production URL

## 19. Android Release

- [ ] 19.1 Create release keystore for app signing
- [ ] 19.2 Configure signing config in build.gradle
- [ ] 19.3 Update API base URL to production Render URL
- [ ] 19.4 Build release APK
- [ ] 19.5 Test release APK on physical devices
- [ ] 19.6 Create app icon and splash screen
- [ ] 19.7 Write Play Store listing (title, description, screenshots)
- [ ] 19.8 Create Play Store developer account
- [ ] 19.9 Upload APK to Play Store (internal testing track)
- [ ] 19.10 Submit for review and publish

## 20. Documentation

- [x] 20.1 Write API documentation with endpoint examples
- [x] 20.2 Create README with setup instructions for backend
- [x] 20.3 Create README with setup instructions for Android
- [x] 20.4 Document database schema with ER diagram
- [x] 20.5 Create user guide with app screenshots
- [x] 20.6 Document Render deployment process
- [x] 20.7 Create troubleshooting guide for common issues
- [x] 20.8 Document environment variables and configuration
