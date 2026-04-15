package com.mvprfidcode.app_k2_workermanager.domain.repository

import kotlinx.coroutines.flow.Flow
import androidx.work.WorkInfo

interface WorkRepository {
    fun getWorkInfosByTag(tag: String): Flow<List<WorkInfo>>
    fun enqueueSequentialWork()
    fun enqueueParallelWork()
    fun enqueuePeriodicWork()
    fun triggerOnDemandWork()
}
