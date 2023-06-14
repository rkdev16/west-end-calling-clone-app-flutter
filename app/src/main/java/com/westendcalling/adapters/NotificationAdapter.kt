package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.accountable.utils.Global
import com.westendcalling.databinding.AdapterNotificationBinding
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.NotificationData
import com.westendcalling.models.TestingResModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NotificationAdapter: ListAdapter<NotificationData,NotificationAdapter.NotificationViewHolder>(DiffUtilCallback()) {

    inner class NotificationViewHolder(private val binding : AdapterNotificationBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(notificationData: NotificationData){
            binding.tvMessage.text = notificationData.message
            binding.tvTime.text = Global.getTimeDifference(notificationData.created_at,SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date()))
        }


    }

    class DiffUtilCallback : DiffUtil.ItemCallback<NotificationData>() {
        override fun areItemsTheSame(
            oldItem: NotificationData,
            newItem: NotificationData
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: NotificationData,
            newItem: NotificationData
        ): Boolean {
            return  oldItem == newItem
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterNotificationBinding.inflate(inflater,parent,false)
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }




}