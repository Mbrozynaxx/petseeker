# Street Cat Logger

A mobile app for logging encounters with street cats. Log where and when you spot a cat, attach photos, add notes, and build a local map of the cats in your neighbourhood.

---

## What it does

- **Catalogue cats** — give each street cat a name and a profile photo.
- **Log encounters** — record GPS coordinates, timestamp, and notes each time you see a cat.
- **Photo gallery** — attach multiple photos per encounter; thumbnails generated automatically.
- **Map view** — see all encounter locations on a Google Map.
- **Offline-first** — Room caches data locally; WorkManager syncs with the backend when connectivity is restored.

---

## Architecture

```
Android app (Kotlin)
    └── Retrofit → REST API
                       └── Node.js / Express backend
                                   └── PostgreSQL
```

The backend is designed to deploy on [Render](https://render.com/) as a web service with a managed PostgreSQL database. The Android app targets API 34 (Android 14).

---

## Quick start

### Backend

```bash
git clone https://github.com/your-org/petseeker.git
cd petseeker

# Install backend dependencies
cd backend && npm install && cd ..

# Configure environment
cp backend/.env.example backend/.env
# Edit backend/.env — set DATABASE_URL

# Create tables
psql $DATABASE_URL -f backend/src/db/schema.sql

# Start dev server (TypeScript, watch mode)
npm run dev
```

The API listens on `http://localhost:3000` by default.

### Android

1. Open the `android/` directory in Android Studio (not the repo root).
2. Wait for Gradle sync.
3. Set your API base URL in `android/app/src/main/kotlin/com/petseeker/streetcatlogger/data/remote/NetworkConfig.kt`.
4. Add your Google Maps API key to `AndroidManifest.xml`.
5. Run on an emulator or physical device.

See [docs/ANDROID_SETUP.md](docs/ANDROID_SETUP.md) for full instructions.

---

## Documentation

| Doc | Description |
|-----|-------------|
| [docs/API.md](docs/API.md) | Complete REST API reference with request/response examples |
| [docs/ANDROID_SETUP.md](docs/ANDROID_SETUP.md) | Android developer setup guide |
| [docs/TROUBLESHOOTING.md](docs/TROUBLESHOOTING.md) | Common issues and fixes |

---

## Tech stack

| Layer | Technology |
|-------|-----------|
| Android UI | Kotlin, Jetpack Compose, Material 3 |
| Android DI | Hilt 2.53 |
| Local database | Room 2.6.1 |
| Networking | Retrofit 2.11.0, OkHttp, Moshi |
| Maps | Maps Compose 4.4.2, Play Services Maps 19 |
| Image loading | Coil 2.7.0 |
| Background sync | WorkManager 2.10.0 |
| Backend runtime | Node.js, Express |
| Backend language | TypeScript |
| Database | PostgreSQL |
| Hosting | Render |
