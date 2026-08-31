package com.example.reminderapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.reminderapp.data.AppDatabase
import com.example.reminderapp.data.Reminder
import com.example.reminderapp.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity(), ReminderAdapter.OnToggleListener, ReminderAdapter.OnDeleteListener {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ReminderAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ReminderAdapter(this, this)
        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        binding.fab.setOnClickListener {
            startActivity(Intent(this, AddReminderActivity::class.java))
        }

        val db = AppDatabase.getInstance(this)
        lifecycleScope.launch {
            db.reminderDao().getAll().collect { list ->
                adapter.submitList(list)
            }
        }
    }

    override fun onToggle(reminderId: Long, enabled: Boolean, title: String, timeMillis: Long) {
        val db = AppDatabase.getInstance(this)
        lifecycleScope.launch {
            val updated = Reminder(id = reminderId, title = title, timeMillis = timeMillis, enabled = enabled)
            if (enabled) ReminderScheduler.schedule(this@MainActivity, reminderId, title, timeMillis)
            else ReminderScheduler.cancel(this@MainActivity, reminderId)
            db.reminderDao().update(updated)
        }
    }

    override fun onDelete(reminder: Reminder) {
        val db = AppDatabase.getInstance(this)
        lifecycleScope.launch {
            ReminderScheduler.cancel(this@MainActivity, reminder.id)
            db.reminderDao().delete(reminder)
        }
    }
}
