package com.petseeker.streetcatlogger.data.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.petseeker.streetcatlogger.data.repository.CatRepository
import com.petseeker.streetcatlogger.data.repository.EncounterRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.concurrent.TimeUnit

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val catRepository: CatRepository,
    private val encounterRepository: EncounterRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            catRepository.refreshCats()
            Result.success()
        } catch (e: Exception) {
            if (runAttemptCount < 3) Result.retry() else Result.failure()
        }
    }

    companion object {
        const val WORK_NAME = "SyncWorker"

        fun buildRequest(): PeriodicWorkRequest =
            PeriodicWorkRequestBuilder<SyncWorker>(6, TimeUnit.HOURS)
                .setConstraints(
                    Constraints.Builder()
                        .setRequiredNetworkType(NetworkType.CONNECTED)
                        .build()
                )
                .build()
    }
}
