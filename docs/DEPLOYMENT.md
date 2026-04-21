# Deployment Guide

## Backend on Render (Free Tier)

### Prerequisites
- GitHub account with this repo pushed
- Render account at render.com

### Steps

1. **Push to GitHub**
   ```
   git push origin main
   ```

2. **Create Render services**
   - Go to render.com → New → Blueprint
   - Connect your GitHub repo
   - Render reads `render.yaml` and creates both the web service and PostgreSQL database automatically

3. **Environment Variables** (set in Render dashboard)
   - `NODE_ENV=production`
   - `DATABASE_URL` — auto-set from database
   - `UPLOAD_DIR=/opt/render/project/uploads`
   - `ALLOWED_ORIGINS=*` (or your app's URL once published)

4. **Verify deployment**
   - Visit `https://your-app.onrender.com/api/health`
   - Should return `{"status":"ok","timestamp":"..."}`

5. **Update Android app**
   - Open `android/app/src/main/kotlin/com/petseeker/streetcatlogger/data/remote/NetworkConfig.kt`
   - Change `BASE_URL` to your Render URL

### Free Tier Limits
- 750 hours/month compute (enough for 24/7)
- PostgreSQL: 1GB storage, 90-day retention
- Service sleeps after 15 min inactivity (first request takes ~30s to wake)

### Photo Storage Note
Photos are stored on Render's ephemeral filesystem. They will be lost on redeploy.
For production use, migrate to cloud storage (S3/Cloudflare R2) by implementing
the storage abstraction in `backend/src/services/photoService.ts`.
