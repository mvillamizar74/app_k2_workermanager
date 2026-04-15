package com.mvprfidcode.app_k2_workermanager.data.worker

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.mvprfidcode.app_k2_workermanager.util.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay

@HiltWorker
class MaintenanceWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Log.d("MaintenanceWorker", "Running maintenance task...")
        return try {
            // Simulate maintenance delay
            delay(4000)
            
            Log.d("MaintenanceWorker", "Maintenance task finished!")
            notificationHelper.showNotification("Work Manager", "Maintenance task finished successfully!")
            Result.success()
        } catch (e: Exception) {
            Log.e("MaintenanceWorker", "Maintenance task failed!", e)
            Result.retry() // Retrying on maintenance failure
        }
    }
}
