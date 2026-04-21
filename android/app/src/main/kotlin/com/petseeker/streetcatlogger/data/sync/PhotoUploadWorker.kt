package com.petseeker.streetcatlogger.data.sync

import android.content.Context
import android.net.Uri
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.petseeker.streetcatlogger.data.services.PhotoUploadService
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class PhotoUploadWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val photoUploadService: PhotoUploadService
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val uriString = inputData.getString(KEY_URI) ?: return Result.failure()
        val encounterId = inputData.getString(KEY_ENCOUNTER_ID)
        val catId = inputData.getString(KEY_CAT_ID)

        return try {
            val uri = Uri.parse(uriString)
            photoUploadService.uploadFromUri(applicationContext, uri, encounterId, catId)
            Result.success()
        } catch (e: Exception) {
            if (runAttemptCount < 3) Result.retry() else Result.failure()
        }
    }

    companion object {
        const val KEY_URI = "uri"
        const val KEY_ENCOUNTER_ID = "encounter_id"
        const val KEY_CAT_ID = "cat_id"

        fun buildRequest(uri: Uri, encounterId: String? = null, catId: String? = null): OneTimeWorkRequest =
            OneTimeWorkRequestBuilder<PhotoUploadWorker>()
                .setInputData(
                    workDataOf(
                        KEY_URI to uri.toString(),
                        KEY_ENCOUNTER_ID to encounterId,
                        KEY_CAT_ID to catId
                    )
                )
                .setConstraints(
                    Constraints.Builder()
                        .setRequiredNetworkType(NetworkType.CONNECTED)
                        .build()
                )
                .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30_000L, java.util.concurrent.TimeUnit.MILLISECONDS)
                .build()
    }
}
