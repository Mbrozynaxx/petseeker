package com.petseeker.streetcatlogger.data.remote

object NetworkConfig {
    // In production, override via BuildConfig.API_BASE_URL
    const val BASE_URL = "http://10.0.2.2:3000/"
    const val CONNECT_TIMEOUT_SECONDS = 30L
    const val READ_TIMEOUT_SECONDS = 60L
}
