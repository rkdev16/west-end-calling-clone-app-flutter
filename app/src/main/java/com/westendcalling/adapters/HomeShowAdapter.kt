package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.accountable.utils.Global
import com.chirp.utils.extentions.loadFromImageUrl
import com.chirp.utils.extentions.loadFromUrl
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.databinding.AdapterHomeShowsBinding
import com.westendcalling.models.ShowsData

class HomeShowAdapter : ListAdapter<ShowsData,HomeShowAdapter.HomeShowViewHolder>(DiffUtilCallback()){
private var mCallback : HomeShowAdapter.IShowInfo?=null




    inner class HomeShowViewHolder(private val binding : AdapterHomeShowsBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(showsData: ShowsData){
            binding.ivShow.loadFromImageUrl(showsData.image?:"")
            binding.tvShowsName.text = showsData.name
            binding.tvDate.text = Global.formatDate(showsData.date?:"")
            binding.tvTime.text = buildString {
                append(showsData.start_time)
                append("-")
                append(showsData.end_time)
            }

        binding.btShowInfo.setSafeOnClickListener {
            mCallback?.onShowInfo(adapterPosition,showsData.id)
        }

        }

    }

    class DiffUtilCallback : DiffUtil.ItemCallback<ShowsData>(){
        override fun areItemsTheSame(oldItem: ShowsData, newItem: ShowsData): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ShowsData, newItem: ShowsData): Boolean {
            return oldItem == newItem
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeShowViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterHomeShowsBinding.inflate(inflater,parent,false)
        return HomeShowViewHolder(binding)
    }


    override fun onBindViewHolder(holder: HomeShowViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }



    fun setonClickListener(callback : IShowInfo){
        mCallback = callback

    }
    interface IShowInfo{
        fun onShowInfo(position: Int,id:Int?)
    }
}