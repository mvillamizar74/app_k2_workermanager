package com.mvprfidcode.app_k2_workermanager.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.work.WorkInfo
import com.mvprfidcode.app_k2_workermanager.databinding.FragmentDetailBinding
import com.mvprfidcode.app_k2_workermanager.ui.viewmodel.SharedWorkViewModel
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SharedWorkViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Observe all work to show a count of active workers
        viewModel.getWorkInfosByTag("sequential_work").observe(viewLifecycleOwner) { updateActiveCount() }
        viewModel.getWorkInfosByTag("parallel_work").observe(viewLifecycleOwner) { updateActiveCount() }
        viewModel.getWorkInfosByTag("periodic_maintenance").observe(viewLifecycleOwner) { updateActiveCount() }
        viewModel.getWorkInfosByTag("on_demand_work").observe(viewLifecycleOwner) { updateActiveCount() }
    }

    private fun updateActiveCount() {
        val seq = viewModel.getWorkInfosByTag("sequential_work").value ?: emptyList()
        val par = viewModel.getWorkInfosByTag("parallel_work").value ?: emptyList()
        val per = viewModel.getWorkInfosByTag("periodic_maintenance").value ?: emptyList()
        val ond = viewModel.getWorkInfosByTag("on_demand_work").value ?: emptyList()

        val activeCount = (seq + par + per + ond).count { it.state == WorkInfo.State.RUNNING || it.state == WorkInfo.State.ENQUEUED }
        binding.textStatus.text = "Active/Enqueued Work Count: $activeCount"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
