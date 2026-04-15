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
class OnDemandWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Log.d("OnDemandWorker", "Performing on-demand work...")
        return try {
            // Simulate processing delay
            delay(1500)
            
            Log.d("OnDemandWorker", "On-demand work complete!")
            notificationHelper.showNotification("Work Manager", "On-Demand Worker finished successfully!")
            Result.success()
        } catch (e: Exception) {
            Log.e("OnDemandWorker", "Error in on-demand work", e)
            Result.failure()
        }
    }
}
