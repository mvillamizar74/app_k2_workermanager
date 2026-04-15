package com.mvprfidcode.app_k2_workermanager.data.worker

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay

@HiltWorker
class FetchDataWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Log.d("FetchDataWorker", "Starting to fetch data...")
        return try {
            // Simulate network delay
            delay(2000)
            
            val fetchedData = "Sample data from server"
            Log.d("FetchDataWorker", "Data fetched successfully")
            
            val outputData = workDataOf("fetched_data" to fetchedData)
            Result.success(outputData)
        } catch (e: Exception) {
            Log.e("FetchDataWorker", "Error fetching data", e)
            Result.failure()
        }
    }
}
