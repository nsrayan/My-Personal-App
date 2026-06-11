package com.calendartodo.app.ui

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.calendartodo.app.R
import com.calendartodo.app.databinding.ActivityMainBinding
import com.calendartodo.app.ui.approval.ApprovalActivity
import com.calendartodo.app.ui.calendar.DailyFragment
import com.calendartodo.app.ui.calendar.MonthlyFragment
import com.calendartodo.app.ui.calendar.WeeklyFragment
import com.calendartodo.app.ui.task.AddTaskActivity
import com.calendartodo.app.ui.task.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.activity.viewModels

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels()

    private val notifPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        requestNotificationPermission()

        if (savedInstanceState == null) {
            loadFragment(DailyFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_daily -> loadFragment(DailyFragment())
                R.id.nav_weekly -> loadFragment(WeeklyFragment())
                R.id.nav_monthly -> loadFragment(MonthlyFragment())
            }
            true
        }

        // Observe navigation to daily view
        viewModel.navigateToDaily.observe(this) { shouldNavigate ->
            if (shouldNavigate == true) {
                binding.bottomNavigation.selectedItemId = R.id.nav_daily
                viewModel.onNavigationHandled()
            }
        }

        binding.fabAddTask.setOnClickListener {
            startActivity(Intent(this, AddTaskActivity::class.java))
        }

        if (intent.getBooleanExtra("openApproval", false)) {
            startActivity(Intent(this, ApprovalActivity::class.java))
        }

        intent.getLongExtra("taskId", -1L).takeIf { it != -1L }?.let { taskId ->
            val intent = Intent(this, com.calendartodo.app.ui.task.TaskDetailActivity::class.java)
            intent.putExtra("taskId", taskId)
            startActivity(intent)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                notifPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}
