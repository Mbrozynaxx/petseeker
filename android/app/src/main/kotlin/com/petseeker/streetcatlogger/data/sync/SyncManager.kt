package com.petseeker.streetcatlogger.data.sync

import android.content.Context
import android.net.Uri
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.WorkManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val workManager = WorkManager.getInstance(context)

    fun schedulePeriodic() {
        workManager.enqueueUniquePeriodicWork(
            SyncWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            SyncWorker.buildRequest()
        )
    }

    fun enqueuePhotoUpload(uri: Uri, encounterId: String? = null, catId: String? = null) {
        workManager.enqueue(PhotoUploadWorker.buildRequest(uri, encounterId, catId))
    }

    fun cancelAll() {
        workManager.cancelAllWork()
    }
}
