package com.calendartodo.app.ui.calendar

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.calendartodo.app.databinding.FragmentMonthlyBinding
import com.calendartodo.app.ui.adapter.MonthlyAdapter
import com.calendartodo.app.ui.task.TaskDetailActivity
import com.calendartodo.app.ui.task.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class MonthlyFragment : Fragment() {

    private var _binding: FragmentMonthlyBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    private lateinit var adapter: MonthlyAdapter
    private val monthFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMonthlyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MonthlyAdapter(
            onDayClick = { dateMs ->
                viewModel.selectDate(dateMs)
                viewModel.navigateToDailyView()
            },
            onTaskClick = { task ->
                startActivity(Intent(requireContext(), TaskDetailActivity::class.java).apply {
                    putExtra("taskId", task.id)
                })
            }
        )
        binding.recyclerMonthly.layoutManager = androidx.recyclerview.widget.GridLayoutManager(requireContext(), 7)
        binding.recyclerMonthly.adapter = adapter

        viewModel.selectedDate.observe(viewLifecycleOwner) { dateMs ->
            val cal = Calendar.getInstance().apply { timeInMillis = dateMs }
            binding.textMonth.text = monthFormat.format(cal.time)
        }

        viewModel.tasksForSelectedMonth.observe(viewLifecycleOwner) { tasks ->
            val dateMs = viewModel.selectedDate.value ?: System.currentTimeMillis()
            adapter.submitData(tasks, dateMs)
        }

        binding.btnPrevMonth.setOnClickListener {
            val cal = Calendar.getInstance().apply {
                timeInMillis = viewModel.selectedDate.value ?: System.currentTimeMillis()
                add(Calendar.MONTH, -1)
            }
            viewModel.selectDate(cal.timeInMillis)
        }

        binding.btnNextMonth.setOnClickListener {
            val cal = Calendar.getInstance().apply {
                timeInMillis = viewModel.selectedDate.value ?: System.currentTimeMillis()
                add(Calendar.MONTH, 1)
            }
            viewModel.selectDate(cal.timeInMillis)
        }

        binding.btnThisMonth.setOnClickListener {
            viewModel.selectDate(System.currentTimeMillis())
        }

        // Show/Hide completed tasks toggle (default unchecked = hide)
        binding.checkboxShowCompleted.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch {
                viewModel.setShowCompletedMonthly(isChecked)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
