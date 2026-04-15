package com.mvprfidcode.app_k2_workermanager.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import com.mvprfidcode.app_k2_workermanager.R
import com.mvprfidcode.app_k2_workermanager.databinding.FragmentMainBinding
import com.mvprfidcode.app_k2_workermanager.ui.viewmodel.SharedWorkViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SharedWorkViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnNavigateDetail.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_detailFragment)
        }

        binding.btnSequentialWork.setOnClickListener {
            viewModel.startSequentialWork()
        }

        binding.btnParallelWork.setOnClickListener {
            viewModel.startParallelWork()
        }

        binding.btnPeriodicWork.setOnClickListener {
            viewModel.startPeriodicWork()
        }

        binding.btnOnDemandWork.setOnClickListener {
            viewModel.triggerOnDemandWork()
        }

        binding.btnClearLogs.setOnClickListener {
            viewModel.clearLogs()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.logs.collect { logs ->
                        binding.textLogs.text = logs
                    }
                }
                launch {
                    viewModel.getWorkInfosByTag("sequential_work").collect { workInfos ->
                        workInfos.forEach { info ->
                            viewModel.addWorkLog(info.id, "Sequential", info.state.name)
                        }
                    }
                }
                launch {
                    viewModel.getWorkInfosByTag("parallel_work").collect { workInfos ->
                        workInfos.forEach { info ->
                            viewModel.addWorkLog(info.id, "Parallel", info.state.name)
                        }
                    }
                }
                launch {
                    viewModel.getWorkInfosByTag("periodic_maintenance").collect { workInfos ->
                        workInfos.forEach { info ->
                            viewModel.addWorkLog(info.id, "Periodic", info.state.name)
                        }
                    }
                }
                launch {
                    viewModel.getWorkInfosByTag("on_demand_work").collect { workInfos ->
                        workInfos.forEach { info ->
                            viewModel.addWorkLog(info.id, "On-Demand", info.state.name)
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
