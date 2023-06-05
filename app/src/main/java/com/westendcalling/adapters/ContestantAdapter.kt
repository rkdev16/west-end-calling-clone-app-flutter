package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.loadFromUrl
import com.westendcalling.databinding.AdapterContestantBinding
import com.westendcalling.models.Contestants
import com.westendcalling.models.TestingResModel

class ContestantAdapter: ListAdapter<Contestants,ContestantAdapter.AdapterContestantViewHolder>(DiffUtilCallback()) {



    inner class AdapterContestantViewHolder(private val binding : AdapterContestantBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(contestants: Contestants){

            binding.tvSong.isSelected = true
            binding.tvSongName.isSelected = true

            val position = adapterPosition + 1
             binding.tvCount.text = position.toString()
            binding.ivProfile.loadFromUrl(contestants.image?:"")
            binding.tvName.text = contestants.name
            binding.tvSong.text = contestants.song_name
            binding.tvSongName.text = contestants.play_name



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
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterContestantViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterContestantBinding.inflate(inflater,parent,false)
        return AdapterContestantViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdapterContestantViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }







}