package com.mvprfidcode.app_k2_workermanager.domain.repository

import androidx.lifecycle.LiveData
import androidx.work.WorkInfo

interface WorkRepository {
    fun getWorkInfosByTag(tag: String): LiveData<List<WorkInfo>>
    fun enqueueSequentialWork()
    fun enqueueParallelWork()
    fun enqueuePeriodicWork()
    fun triggerOnDemandWork()
}
