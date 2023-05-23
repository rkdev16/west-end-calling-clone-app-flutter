package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.loadFromUrl
import com.westendcalling.databinding.AdapterJudgesBinding
import com.westendcalling.models.Judges
import com.westendcalling.models.TestingResModel

class JudgesAdapter : ListAdapter<Judges,JudgesAdapter.AdapterJudgesViewHolder>(DiffUtilCallback()) {


    inner class AdapterJudgesViewHolder(private val binding : AdapterJudgesBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(judges: Judges){
            binding.ivProfile.loadFromUrl(judges.image?:"")
            binding.tvName.text = judges.name
            binding.tvDescription.text = judges.description
        }


    }


    class DiffUtilCallback : DiffUtil.ItemCallback<Judges>(){
        override fun areItemsTheSame(oldItem: Judges, newItem: Judges): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: Judges, newItem: Judges): Boolean {
            return oldItem == newItem
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterJudgesViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterJudgesBinding.inflate(inflater,parent,false)
        return AdapterJudgesViewHolder(binding)
    }



    override fun onBindViewHolder(holder: AdapterJudgesViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }





}