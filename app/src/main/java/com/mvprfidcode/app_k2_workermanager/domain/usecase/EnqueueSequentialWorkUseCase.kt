package com.mvprfidcode.app_k2_workermanager.domain.usecase

import com.mvprfidcode.app_k2_workermanager.domain.repository.WorkRepository
import javax.inject.Inject

class EnqueueSequentialWorkUseCase @Inject constructor(
    private val repository: WorkRepository
) {
    operator fun invoke() {
        repository.enqueueSequentialWork()
    }
}
