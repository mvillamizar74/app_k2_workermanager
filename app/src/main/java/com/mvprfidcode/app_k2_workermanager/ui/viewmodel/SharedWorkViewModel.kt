package com.mvprfidcode.app_k2_workermanager.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.work.WorkInfo
import com.mvprfidcode.app_k2_workermanager.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

@HiltViewModel
class SharedWorkViewModel @Inject constructor(
    private val getWorkInfosUseCase: GetWorkInfosUseCase,
    private val enqueueSequentialWorkUseCase: EnqueueSequentialWorkUseCase,
    private val enqueueParallelWorkUseCase: EnqueueParallelWorkUseCase,
    private val enqueuePeriodicWorkUseCase: EnqueuePeriodicWorkUseCase,
    private val triggerOnDemandWorkUseCase: TriggerOnDemandWorkUseCase
) : ViewModel() {

    private val _logs = MutableStateFlow<String>("")
    val logs: StateFlow<String> = _logs.asStateFlow()

    private val loggedWorkStates = mutableMapOf<java.util.UUID, String>()

    fun addLog(message: String) {
        _logs.value = "${_logs.value}\n$message"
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

    fun getWorkInfosByTag(tag: String): Flow<List<WorkInfo>> {
        return getWorkInfosUseCase(tag)
    }

    val activeWorkCount: Flow<Int> = combine(
        getWorkInfosByTag("sequential_work"),
        getWorkInfosByTag("parallel_work"),
        getWorkInfosByTag("periodic_maintenance"),
        getWorkInfosByTag("on_demand_work")
    ) { seq, par, per, ond ->
        (seq + par + per + ond).count { 
            it.state == WorkInfo.State.RUNNING || it.state == WorkInfo.State.ENQUEUED 
        }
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
