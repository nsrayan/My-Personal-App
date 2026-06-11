package com.calendartodo.app.ui.calendar

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.calendartodo.app.databinding.FragmentWeeklyBinding
import com.calendartodo.app.ui.adapter.WeeklyAdapter
import com.calendartodo.app.ui.task.TaskDetailActivity
import com.calendartodo.app.ui.task.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class WeeklyFragment : Fragment() {

    private var _binding: FragmentWeeklyBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    private lateinit var adapter: WeeklyAdapter
    private val weekFormat = SimpleDateFormat("MMM dd", Locale.getDefault())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentWeeklyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = WeeklyAdapter { task ->
            startActivity(Intent(requireContext(), TaskDetailActivity::class.java).apply {
                putExtra("taskId", task.id)
            })
        }
        binding.recyclerWeekly.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(
            requireContext(), androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL, false
        )
        binding.recyclerWeekly.adapter = adapter

        viewModel.selectedDate.observe(viewLifecycleOwner) { dateMs ->
            val (start, end) = getWeekRange(dateMs)
            binding.textWeekRange.text = "${weekFormat.format(Date(start))} – ${weekFormat.format(Date(end - 1))}"
        }

        viewModel.tasksForSelectedWeek.observe(viewLifecycleOwner) { tasks ->
            val dateMs = viewModel.selectedDate.value ?: System.currentTimeMillis()
            val (start, _) = getWeekRange(dateMs)
            adapter.submitData(tasks, start)
        }

        binding.btnPrevWeek.setOnClickListener {
            val current = viewModel.selectedDate.value ?: System.currentTimeMillis()
            viewModel.selectDate(current - 7 * 86_400_000L)
        }

        binding.btnNextWeek.setOnClickListener {
            val current = viewModel.selectedDate.value ?: System.currentTimeMillis()
            viewModel.selectDate(current + 7 * 86_400_000L)
        }

        binding.btnThisWeek.setOnClickListener {
            viewModel.selectDate(System.currentTimeMillis())
        }

        // Show/Hide completed tasks toggle (default unchecked = hide)
        binding.checkboxShowCompleted.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                viewModel.setShowCompletedWeekly(isChecked)
            }
        }
    }

    private fun getWeekRange(dateMs: Long): Pair<Long, Long> {
        val cal = Calendar.getInstance().apply {
            timeInMillis = dateMs
            set(Calendar.DAY_OF_WEEK, firstDayOfWeek)
            set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }
        val start = cal.timeInMillis
        cal.add(Calendar.WEEK_OF_YEAR, 1)
        return Pair(start, cal.timeInMillis)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
