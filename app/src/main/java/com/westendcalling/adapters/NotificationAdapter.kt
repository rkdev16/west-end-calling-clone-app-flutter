package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterNotificationBinding
import com.westendcalling.models.TestingResModel

class NotificationAdapter: RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {
    val data = arrayListOf(
        TestingResModel("Profile Updated Successfully"),
        TestingResModel("Thanks For Voting"),
        TestingResModel("Profile Image updated successfully"),
        TestingResModel("Thanks for Voting"),
        TestingResModel("Result are out"),
    )

    inner class NotificationViewHolder(private val binding : AdapterNotificationBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(testingResModel: TestingResModel){
            binding.tvMessage.text = testingResModel.testing
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterNotificationBinding.inflate(inflater,parent,false)
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bindView(data[position])
    }

    override fun getItemCount(): Int {
        return data.size
    }


}