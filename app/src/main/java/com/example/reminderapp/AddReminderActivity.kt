package com.example.reminderapp

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.reminderapp.data.AppDatabase
import com.example.reminderapp.data.Reminder
import com.example.reminderapp.databinding.ActivityAddReminderBinding
import kotlinx.coroutines.launch
import java.util.*

class AddReminderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddReminderBinding
    private var timeMillis: Long = System.currentTimeMillis()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddReminderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.pickDateBtn.setOnClickListener { pickDateTime() }
        binding.saveBtn.setOnClickListener {
            val title = binding.titleEdit.text.toString().ifBlank { "تذكير" }
            val reminder = Reminder(title = title, timeMillis = timeMillis, enabled = true)
            val db = AppDatabase.getInstance(this)
            lifecycleScope.launch {
                val id = db.reminderDao().insert(reminder)
                ReminderScheduler.schedule(this@AddReminderActivity, id, title, timeMillis)
                finish()
            }
        }
    }

    private fun pickDateTime() {
        val cal = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            cal.set(Calendar.YEAR, y); cal.set(Calendar.MONTH, m); cal.set(Calendar.DAY_OF_MONTH, d)
            TimePickerDialog(this, { _, hour, minute ->
                cal.set(Calendar.HOUR_OF_DAY, hour); cal.set(Calendar.MINUTE, minute); cal.set(Calendar.SECOND, 0)
                timeMillis = cal.timeInMillis
                binding.pickDateBtn.text = java.text.DateFormat.getDateTimeInstance().format(Date(timeMillis))
            }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
    }
}
