package com.mvprfidcode.app_k2_workermanager.data.repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.mvprfidcode.app_k2_workermanager.data.worker.FetchDataWorker
import com.mvprfidcode.app_k2_workermanager.data.worker.MaintenanceWorker
import com.mvprfidcode.app_k2_workermanager.data.worker.OnDemandWorker
import com.mvprfidcode.app_k2_workermanager.data.worker.ProcessDataWorker
import com.mvprfidcode.app_k2_workermanager.domain.repository.WorkRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkRepositoryImpl @Inject constructor(
    private val workManager: WorkManager
) : WorkRepository {

    override fun getWorkInfosByTag(tag: String): LiveData<List<WorkInfo>> {
        return workManager.getWorkInfosByTagLiveData(tag)
    }

    override fun enqueueSequentialWork() {
        val fetchRequest = OneTimeWorkRequestBuilder<FetchDataWorker>()
            .addTag("sequential_work")
            .build()
        
        val processRequest = OneTimeWorkRequestBuilder<ProcessDataWorker>()
            .addTag("sequential_work")
            .build()
        
        workManager.beginUniqueWork(
            "sequential_chain",
            ExistingWorkPolicy.REPLACE,
            fetchRequest
        ).then(processRequest)
        .enqueue()
    }

    override fun enqueueParallelWork() {
        val work1 = OneTimeWorkRequestBuilder<FetchDataWorker>()
            .addTag("parallel_work")
            .build()
        val work2 = OneTimeWorkRequestBuilder<FetchDataWorker>()
            .addTag("parallel_work")
            .build()
        val process = OneTimeWorkRequestBuilder<ProcessDataWorker>()
            .addTag("parallel_work")
            .build()

        workManager.beginUniqueWork(
            "parallel_chain",
            ExistingWorkPolicy.REPLACE,
            listOf(work1, work2)
        ).then(process)
        .enqueue()
    }

    override fun enqueuePeriodicWork() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.UNMETERED)
            .setRequiresCharging(true)
            .build()

        val periodicRequest = PeriodicWorkRequestBuilder<MaintenanceWorker>(1, TimeUnit.DAYS)
            .setConstraints(constraints)
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.HOURS)
            .addTag("periodic_maintenance")
            .build()

        workManager.enqueueUniquePeriodicWork(
            "maintenance_task",
            ExistingPeriodicWorkPolicy.KEEP,
            periodicRequest
        )
    }

    override fun triggerOnDemandWork() {
        val onDemandRequest = OneTimeWorkRequestBuilder<OnDemandWorker>()
            .addTag("on_demand")
            .build()
        
        workManager.enqueue(onDemandRequest)
    }
}
