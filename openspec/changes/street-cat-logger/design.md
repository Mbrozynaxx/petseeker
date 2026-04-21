## Context

This is a new application for tracking street cat encounters. Users need a mobile-friendly interface to quickly log sightings while in the field, with photo uploads, location tracking, and observation forms. The app must support offline-first capability since users may encounter cats in areas with poor connectivity.

Current state: New project, no existing codebase or infrastructure.

Constraints:
- Must work well on mobile devices (primary use case is in the field)
- Photo uploads should be efficient even on slow connections
- Location tracking requires user permission handling
- Need to uniquely identify cats across multiple encounters

## Goals / Non-Goals

**Goals:**
- Build a responsive web application that works on mobile and desktop
- Enable quick encounter logging with minimal friction
- Provide reliable photo storage and retrieval
- Support location tracking for each encounter
- Allow users to build and browse a catalog of known street cats

**Non-Goals:**
- Multi-user collaboration or sharing (single-user app initially)
- Real-time cat location tracking or alerts
- AI-based cat identification from photos
- Integration with veterinary or animal control systems

## Decisions

### Architecture: Native Android + Cloud Backend

**Decision:** Native Android app (Kotlin) with REST API backend (Node.js/Express) and PostgreSQL database hosted on Render.

**Rationale:** 
- Native Android provides best mobile performance and access to device features (camera, geolocation)
- Kotlin is modern, type-safe, and preferred for Android development
- PostgreSQL on Render free tier includes 1GB storage, automatic backups, and better scaling than SQLite
- Render provides free hosting with GitHub auto-deployment and no cold starts for databases
- REST API keeps frontend and backend loosely coupled

**Alternatives considered:**
- PWA: Rejected in favor of native app for better performance and device integration
- SQLite: Rejected in favor of PostgreSQL for better free hosting options and future scaling
- Other hosting (Vercel/Netlify): Rejected because they don't include free database tiers

### Data Model: Normalized Relational Schema

**Decision:** Three main entities: Cats, Encounters, Photos

```
Cats: id (UUID), name, profile_photo_id, created_at, updated_at
Encounters: id (UUID), cat_id (FK), location_lat, location_lng, timestamp, notes, created_at
Photos: id (UUID), encounter_id (FK, nullable), cat_id (FK, nullable), file_path, thumbnail_path, created_at
```

**Rationale:**
- UUIDs enable offline-first creation without server coordination
- Separate Photos table allows multiple photos per encounter and profile photo reuse
- Normalized structure prevents data duplication
- Notes field provides flexibility for observation questions

**Alternatives considered:**
- Document database: Rejected for simplicity; relational model is clearer for this use case
- Embedded photo data: Rejected due to blob storage inefficiency in queries

### Photo Storage: Local Filesystem with Compression

**Decision:** Store photos as files on server filesystem with database references, using on-upload compression and thumbnail generation.

**Rationale:**
- Simpler than cloud storage integration (no credentials, no external dependencies)
- Filesystem access is fast for serving images
- Thumbnail generation reduces bandwidth for list views
- Compression reduces storage without visible quality loss

**Alternatives considered:**
- Cloud storage (S3/Azure): Rejected for initial version to minimize dependencies and costs
- Database blob storage: Rejected due to poor performance and database size concerns

### Location Handling: Browser Geolocation API

**Decision:** Use browser Geolocation API with user permission prompts, fallback to manual entry.

**Rationale:**
- Native browser API works across all modern mobile browsers
- No additional mapping service dependencies
- Lat/lng storage is simple and portable
- Manual fallback handles permission denials gracefully

**Alternatives considered:**
- Always-required location: Rejected to avoid blocking users who deny permissions
- Third-party geolocation services: Rejected to avoid API dependencies and costs

### Frontend Framework: Native Android with Kotlin

**Decision:** Native Android app using Kotlin, Jetpack Compose for UI, Room for local caching, and Retrofit for API calls.

**Rationale:**
- Kotlin is the recommended language for Android development (officially supported by Google)
- Jetpack Compose provides modern, declarative UI with less boilerplate than XML layouts
- Room enables offline-first capability with local database caching
- Retrofit simplifies REST API integration with type-safe HTTP client
- Native app provides best performance and full access to device capabilities

**Alternatives considered:**
- React Native: Rejected to avoid JavaScript bridge overhead and ensure best performance
- Flutter: Rejected to stay within Android ecosystem and use Kotlin
- Java: Rejected in favor of Kotlin for modern syntax and null safety

## Risks / Trade-offs

### [Risk] Photo upload failures on poor connectivity
**Mitigation:** Implement chunked uploads with resume capability, queue failed uploads for retry with background sync API

### [Risk] Users create duplicate cat profiles for the same cat
**Mitigation:** Design UI to encourage searching existing cats before creating new ones; future enhancement could add photo similarity detection

### [Risk] Location permission denial blocks core functionality
**Mitigation:** Make location optional with manual entry fallback, degrade gracefully without blocking encounter creation

### [Risk] Local filesystem storage doesn't scale to cloud deployment
**Mitigation:** Abstract storage layer behind an interface to enable future swap to S3/cloud storage without schema changes

### [Trade-off] Offline-first adds implementation complexity
**Accepted:** Critical for field use case; worth the investment in service workers and sync logic

### [Trade-off] SQLite limits to single-server deployment
**Accepted:** Sufficient for MVP; can migrate to PostgreSQL when multi-user or horizontal scaling is needed

## Migration Plan

Not applicable - new application, no existing users or data to migrate.

Deployment:

**Backend (Render):**
1. Connect GitHub repository to Render
2. Configure environment variables (database URL, photo storage path)
3. Render auto-deploys on git push to main branch
4. PostgreSQL database provisioned automatically on Render free tier
5. Create photos storage directory with appropriate permissions

**Android App:**
1. Build release APK using Android Studio
2. Sign APK with release keystore
3. Distribute via Google Play Store or direct APK download
4. Configure API base URL to point to Render backend

Rollback: Git revert + Render auto-redeploys previous version.

## Open Questions

- Should we support multiple users or keep it single-user? (Decision: single-user for MVP)
- What observation questions should the encounter form include? (Decision: start with free-form notes field, iterate based on user feedback)
- Should encounters be editable after creation? (Decision: yes, allow full CRUD operations)
