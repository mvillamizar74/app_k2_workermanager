package com.mvprfidcode.app_k2_workermanager.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.work.WorkInfo
import com.mvprfidcode.app_k2_workermanager.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SharedWorkViewModel @Inject constructor(
    private val getWorkInfosUseCase: GetWorkInfosUseCase,
    private val enqueueSequentialWorkUseCase: EnqueueSequentialWorkUseCase,
    private val enqueueParallelWorkUseCase: EnqueueParallelWorkUseCase,
    private val enqueuePeriodicWorkUseCase: EnqueuePeriodicWorkUseCase,
    private val triggerOnDemandWorkUseCase: TriggerOnDemandWorkUseCase
) : ViewModel() {

    private val _logs = MutableLiveData<String>("")
    val logs: LiveData<String> get() = _logs

    private val loggedWorkStates = mutableMapOf<java.util.UUID, String>()

    fun addLog(message: String) {
        val currentLogs = _logs.value ?: ""
        _logs.value = "$currentLogs\n$message"
    }

    fun addWorkLog(id: java.util.UUID, tag: String, state: String) {
        val lastState = loggedWorkStates[id]
        if (lastState != state) {
            loggedWorkStates[id] = state
            addLog("$tag: ${id.toString().takeLast(5)} -> $state")
        }
    }

    fun clearLogs() {
        _logs.value = ""
        loggedWorkStates.clear()
    }

    fun getWorkInfosByTag(tag: String): LiveData<List<WorkInfo>> {
        return getWorkInfosUseCase(tag)
    }

    fun startSequentialWork() {
        enqueueSequentialWorkUseCase()
        addLog("Sequential Work Enqueued")
    }

    fun startParallelWork() {
        enqueueParallelWorkUseCase()
        addLog("Parallel Work Enqueued")
    }

    fun startPeriodicWork() {
        enqueuePeriodicWorkUseCase()
        addLog("Periodic Work Enqueued")
    }

    fun triggerOnDemandWork() {
        triggerOnDemandWorkUseCase()
        addLog("On-Demand Work Triggered")
    }
}
