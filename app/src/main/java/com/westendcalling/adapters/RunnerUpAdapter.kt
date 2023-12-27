package com.westendcalling.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.show
import com.westendcalling.R
import com.westendcalling.databinding.AdapterJudgesBinding
import com.westendcalling.databinding.AdapterRunnerUpBinding
import com.westendcalling.models.Contestants
import com.westendcalling.models.Judges

class RunnerUpAdapter(val context : Context) : ListAdapter<Contestants, RunnerUpAdapter.AdapterRunnerUpViewHolder>(DiffUtilCallback()) {


    inner class AdapterRunnerUpViewHolder(private val binding : AdapterRunnerUpBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(contestants: Contestants){
         if (adapterPosition == currentList.size-1){
             binding.ivWinner.foreground = ContextCompat.getDrawable(context, R.drawable.bg_circle_red)
             binding.ivAudience.show(true)
         }else{
             binding.ivWinner.foreground = null
         }


            binding.ivWinner.loadFromUrl(contestants.image?:"")
            binding.tvRunnerUpName.text = contestants.name

        }


    }


    class DiffUtilCallback : DiffUtil.ItemCallback<Contestants>(){
        override fun areItemsTheSame(oldItem: Contestants, newItem: Contestants): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: Contestants, newItem: Contestants): Boolean {
            return oldItem == newItem
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterRunnerUpViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterRunnerUpBinding.inflate(inflater,parent,false)
        return AdapterRunnerUpViewHolder(binding)
    }



    override fun onBindViewHolder(holder: AdapterRunnerUpViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }






}