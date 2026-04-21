# Troubleshooting

---

## Backend

### Backend won't start — "DATABASE_URL is not set" / connection refused

The server requires a `DATABASE_URL` environment variable pointing to a running PostgreSQL instance.

1. Create `backend/.env`:
   ```
   DATABASE_URL=postgres://user:password@localhost:5432/streetcatlogger
   PORT=3000
   ```
2. Make sure PostgreSQL is running and the database exists:
   ```bash
   psql $DATABASE_URL -c '\l'
   ```
3. Run the schema if starting fresh:
   ```bash
   psql $DATABASE_URL -f backend/src/db/schema.sql
   ```

### Backend won't start — "EADDRINUSE: address already in use"

Something else is already on the configured port.

```bash
# Find the process using port 3000
lsof -i :3000        # macOS / Linux
netstat -ano | findstr :3000   # Windows

# Kill it, or change PORT in backend/.env
```

---

## Photos

### Photos not serving — 500 error or file not found

The server reads `UPLOAD_DIR` (or a hardcoded path in `photoService.ts`) to write uploaded files. If the directory does not exist or is not writable, uploads fail silently and `GET /api/photos/:id` returns a 500.

1. Check that the upload directory exists and the process has write permission:
   ```bash
   ls -la uploads/
   chmod 755 uploads/
   ```
2. On Render or other PaaS, the filesystem is ephemeral — uploaded photos are lost on redeploy. Use object storage (S3, Cloudflare R2) for production.

---

## Android — connectivity

### App can't connect to the local backend (emulator)

`localhost` and `127.0.0.1` inside the Android emulator refer to the emulator itself, not your host machine. Use the special alias instead:

```
http://10.0.2.2:3000/
```

Update `NetworkConfig.BASE_URL` in `android/app/src/main/kotlin/com/petseeker/streetcatlogger/data/remote/NetworkConfig.kt`.

Also confirm the backend is listening on `0.0.0.0` (not just `127.0.0.1`), and that no firewall is blocking port 3000.

### App can't connect on a physical device over USB / Wi-Fi

The device must reach the host machine's IP. Find your local IP:

```bash
# macOS / Linux
ipconfig getifaddr en0

# Windows
ipconfig | findstr "IPv4"
```

Set `BASE_URL` to `http://192.168.x.x:3000/`. The device and host must be on the same network.

---

## Android — location

### Location not updating / permission denied

1. The app requests `ACCESS_FINE_LOCATION` at runtime. If the user denied it, go to device **Settings → Apps → Street Cat Logger → Permissions** and grant Location.
2. On the emulator, the GPS defaults to a fixed position or no signal. Open **Extended Controls (...)  → Location** in the emulator toolbar to set coordinates or play a GPX route.
3. On Android 10+, background location requires an explicit `ACCESS_BACKGROUND_LOCATION` grant — the current manifest does not request it, so location is only available while the app is in the foreground.

---

## Android — maps

### Map shows blank / grey tiles

The Google Maps tile server is not receiving a valid API key.

1. Confirm that `AndroidManifest.xml` contains:
   ```xml
   <meta-data
       android:name="com.google.android.geo.API_KEY"
       android:value="YOUR_KEY" />
   ```
   inside `<application>`, not `<activity>`.
2. In Google Cloud Console, verify the key has **Maps SDK for Android** enabled.
3. Check that the key's package restriction matches `com.petseeker.streetcatlogger`.
4. Verify the SHA-1 of your signing cert matches what is registered:
   ```bash
   keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android
   ```
5. Look at Logcat for `Google Maps Android API` tag — it logs the specific auth failure reason.

---

## Android — Room

### "Room cannot verify the data integrity" crash on launch

This happens when the database schema version in code does not match the on-device database.

**Development**: add `.fallbackToDestructiveMigration()` to the `RoomDatabase.Builder` — this drops and recreates the database.

**Production**: provide an explicit `Migration` object:
```kotlin
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE encounters ADD COLUMN location_accuracy_meters REAL")
    }
}
// ...
Room.databaseBuilder(...)
    .addMigrations(MIGRATION_1_2)
    .build()
```

Never use `fallbackToDestructiveMigration()` in a release build — it deletes all local data.

---

## Android — Hilt

### "Dagger/MissingComponent" or "cannot find symbol" at compile time

The project uses KSP (not KAPT) for Hilt code generation. Common causes:

- Mixed `kapt` and `ksp` dependencies in `build.gradle.kts` — use only `ksp(...)` for Hilt and Room compilers.
- Stale generated code — run **Build → Clean Project**, then rebuild.
- Missing `@HiltAndroidApp` on the `Application` class (`StreetCatApp`) or `@AndroidEntryPoint` on an Activity/Fragment.
