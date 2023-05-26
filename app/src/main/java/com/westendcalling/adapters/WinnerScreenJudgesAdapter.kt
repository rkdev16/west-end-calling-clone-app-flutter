package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.loadFromUrl
import com.westendcalling.databinding.AdapterJudgesBinding
import com.westendcalling.databinding.AdapterJudgesWinnnerScreenBinding
import com.westendcalling.models.Judges
import com.westendcalling.models.TestingResModel

class WinnerScreenJudgesAdapter : ListAdapter<Judges,WinnerScreenJudgesAdapter.WinnerScreenViewHolder>(DiffUtilCallback()) {


    inner class WinnerScreenViewHolder(private val binding : AdapterJudgesWinnnerScreenBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(judges: Judges){
            binding.ivProfile.loadFromUrl(judges.image?:"")
            binding.tvName.text = judges.name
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
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WinnerScreenViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterJudgesWinnnerScreenBinding.inflate(inflater,parent,false)
        return WinnerScreenViewHolder(binding)
    }



    override fun onBindViewHolder(holder: WinnerScreenViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }




}