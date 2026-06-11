package com.calendartodo.app.ui.calendar

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.calendartodo.app.data.model.TimeSlotEngine
import com.calendartodo.app.databinding.FragmentDailyBinding
import com.calendartodo.app.ui.adapter.DailyTimelineAdapter
import com.calendartodo.app.ui.task.TaskDetailActivity
import com.calendartodo.app.ui.task.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class DailyFragment : Fragment() {

    private var _binding: FragmentDailyBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    private lateinit var adapter: DailyTimelineAdapter
    private val dateFormat = SimpleDateFormat("EEE, MMM dd yyyy", Locale.getDefault())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDailyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = DailyTimelineAdapter { task ->
            startActivity(Intent(requireContext(), TaskDetailActivity::class.java).apply {
                putExtra("taskId", task.id)
            })
        }
        binding.recyclerTimeline.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        binding.recyclerTimeline.adapter = adapter

        viewModel.selectedDate.observe(viewLifecycleOwner) { dateMs ->
            binding.textDate.text = dateFormat.format(Date(dateMs))
            val slots = TimeSlotEngine.getSlotsForDay(dateMs)
            viewModel.tasksForSelectedDay.observe(viewLifecycleOwner) { tasks ->
                adapter.submitData(slots, tasks)
            }
        }

        binding.btnPrevDay.setOnClickListener {
            val current = viewModel.selectedDate.value ?: System.currentTimeMillis()
            viewModel.selectDate(current - 86_400_000L)
        }

        binding.btnNextDay.setOnClickListener {
            val current = viewModel.selectedDate.value ?: System.currentTimeMillis()
            viewModel.selectDate(current + 86_400_000L)
        }

        binding.btnToday.setOnClickListener {
            viewModel.selectDate(System.currentTimeMillis())
        }

        // Show/Hide completed tasks toggle
        binding.checkboxShowCompleted.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                viewModel.setShowCompletedDaily(isChecked)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
