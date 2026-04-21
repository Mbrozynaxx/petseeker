package com.petseeker.streetcatlogger.data.remote

object NetworkConfig {
    // In production, override via BuildConfig.API_BASE_URL
    const val BASE_URL = "https://your-app.onrender.com/"
    const val CONNECT_TIMEOUT_SECONDS = 30L
    const val READ_TIMEOUT_SECONDS = 60L
}
