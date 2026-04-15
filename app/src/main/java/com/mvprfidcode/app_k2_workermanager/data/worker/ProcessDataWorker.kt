package com.mvprfidcode.app_k2_workermanager.data.worker

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.mvprfidcode.app_k2_workermanager.util.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay

@HiltWorker
class ProcessDataWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val inputData = inputData.getString("fetched_data") ?: "No data found"
        Log.d("ProcessDataWorker", "Starting to process data: $inputData")

        return try {
            // Simulate processing delay
            delay(3000)
            
            val processedResult = inputData.uppercase()
            Log.d("ProcessDataWorker", "Data processed: $processedResult")
            
            val outputData = workDataOf("processed_result" to processedResult)
            notificationHelper.showNotification("Work Manager", "Data processing complete: $processedResult")
            Result.success(outputData)
        } catch (e: Exception) {
            Log.e("ProcessDataWorker", "Error processing data", e)
            Result.failure()
        }
    }
}
