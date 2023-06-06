package com.westendcalling.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.show
import com.westendcalling.R
import com.westendcalling.databinding.AdapterContenstantListBinding
import com.westendcalling.models.Contestants
import com.westendcalling.models.TestingResModel

class ContestantListAdapter(val context : Context) : ListAdapter<Contestants,ContestantListAdapter.ContestantListViewHolder>(DiffUtilCallback()) {
private var mCallback : ContestantListAdapter.ISelectContestant?=null





inner class ContestantListViewHolder(private val binding : AdapterContenstantListBinding) : RecyclerView.ViewHolder(binding.root){
    fun bindView(contestants: Contestants){
        binding.ivProfile.loadFromUrl(contestants.image?:"")
        binding.tvName.text = contestants.name
        binding.tvMusic.text = contestants.song_name
        binding.tvMusicAlbum.text = contestants.play_name

   /* if (contestants.is_vote == 0){
        binding.root.isEnabled = true
        binding.tvVoted.show(false)
    }else{
        binding.root.isEnabled = false
        binding.tvVoted.show(true)
    }*/
         if (contestants.isSelected){
             binding.ivCheck.visibility = View.VISIBLE
         }else{
             binding.ivCheck.visibility = View.GONE
         }

        binding.root.setOnClickListener {
          //  toggleSelectedPosition()
            mCallback?.onSelectContestant(adapterPosition,contestants.id,contestants.name)
        }

    }

  /*  private fun toggleSelectedPosition() {
        if (!binding.tvName.isSelected) {
            binding.ivCheck.visibility = View.VISIBLE
            binding.tvName.isSelected = true

        } else {
            binding.ivCheck.visibility = View.GONE
            binding.tvName.isSelected = false
        }


    }*/
}


    class DiffUtilCallback : DiffUtil.ItemCallback<Contestants>(){
        override fun areItemsTheSame(oldItem: Contestants, newItem: Contestants): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Contestants, newItem: Contestants): Boolean {
            return oldItem == newItem
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContestantListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterContenstantListBinding.inflate(inflater,parent,false)
        return ContestantListViewHolder(binding)
    }



    override fun onBindViewHolder(holder: ContestantListViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }

    fun notifySelectedItem(position: Int, status : Boolean){
        val  list = currentList.toMutableList()
        list[position].isSelected = status
        submitList(list)
        notifyDataSetChanged()


    }


    fun setOnSelectedListener(callback :ISelectContestant ){
        mCallback = callback

    }
    interface ISelectContestant{
        fun onSelectContestant(position: Int,id : Int?,name: String?)

    }
}