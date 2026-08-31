package com.example.reminderapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.reminderapp.data.Reminder
import com.example.reminderapp.databinding.ItemReminderBinding
import java.text.SimpleDateFormat
import java.util.*

class ReminderAdapter(
    private val toggleListener: OnToggleListener,
    private val deleteListener: OnDeleteListener
) : ListAdapter<Reminder, ReminderAdapter.VH>(DIFF) {

    interface OnToggleListener {
        fun onToggle(reminderId: Long, enabled: Boolean, title: String, timeMillis: Long)
    }
    interface OnDeleteListener {
        fun onDelete(reminder: Reminder)
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Reminder>() {
            override fun areItemsTheSame(oldItem: Reminder, newItem: Reminder) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Reminder, newItem: Reminder) = oldItem == newItem
        }
        private val df = SimpleDateFormat.getDateTimeInstance()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemReminderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val r = getItem(position)
        holder.bind(r)
    }

    inner class VH(private val b: ItemReminderBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(r: Reminder) {
            b.title.text = r.title
            b.time.text = df.format(Date(r.timeMillis))
            b.enabledSwitch.isChecked = r.enabled
            b.enabledSwitch.setOnCheckedChangeListener { _, isChecked ->
                toggleListener.onToggle(r.id, isChecked, r.title, r.timeMillis)
            }
            b.deleteBtn.setOnClickListener { deleteListener.onDelete(r) }
        }
    }
}
