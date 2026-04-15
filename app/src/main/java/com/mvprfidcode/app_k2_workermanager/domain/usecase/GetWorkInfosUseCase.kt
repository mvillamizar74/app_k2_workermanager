package com.mvprfidcode.app_k2_workermanager.domain.usecase

import kotlinx.coroutines.flow.Flow
import androidx.work.WorkInfo
import com.mvprfidcode.app_k2_workermanager.domain.repository.WorkRepository
import javax.inject.Inject

class GetWorkInfosUseCase @Inject constructor(
    private val repository: WorkRepository
) {
    operator fun invoke(tag: String): Flow<List<WorkInfo>> {
        return repository.getWorkInfosByTag(tag)
    }
}
