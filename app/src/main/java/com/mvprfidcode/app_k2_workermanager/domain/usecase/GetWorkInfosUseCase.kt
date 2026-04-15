package com.mvprfidcode.app_k2_workermanager.domain.usecase

import androidx.lifecycle.LiveData
import androidx.work.WorkInfo
import com.mvprfidcode.app_k2_workermanager.domain.repository.WorkRepository
import javax.inject.Inject

class GetWorkInfosUseCase @Inject constructor(
    private val repository: WorkRepository
) {
    operator fun invoke(tag: String): LiveData<List<WorkInfo>> {
        return repository.getWorkInfosByTag(tag)
    }
}
