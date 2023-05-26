package com.westendcalling.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.accountable.utils.Global
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.R
import com.westendcalling.databinding.AdapterHomeShowsBinding
import com.westendcalling.databinding.AdapterResultBinding
import com.westendcalling.models.ShowsData
import com.westendcalling.models.TestingResModel

class ResultAdapter(val context : Context) : ListAdapter<ShowsData, ResultAdapter.ResultViewHolder>(DiffUtilCallback()) {
    private var mCallback: ResultAdapter.IResult? = null


    inner class ResultViewHolder(private val binding: AdapterResultBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindView(showsData: ShowsData) {
            binding.tvShowsName.text = showsData.name
            binding.tvDate.text = Global.formatDate(showsData.date ?: "")
            binding.tvTime.text = buildString {
                append(showsData.start_time)
                append("-")
                append(showsData.end_time)
            }

            if(showsData.result_status == 0) {
                binding.btResult.isEnabled = false
                binding.btResult.backgroundTintList = ContextCompat.getColorStateList(context,R.color.color_A8)
            }else{
                binding.btResult.isEnabled = true
                binding.btResult.background = ContextCompat.getDrawable(context,R.drawable.button_gradient)
            }
            binding.btResult.setSafeOnClickListener {
                mCallback?.onResultClick(adapterPosition, showsData.id)
            }
        }
    }


    class DiffUtilCallback : DiffUtil.ItemCallback<ShowsData>() {
        override fun areItemsTheSame(oldItem: ShowsData, newItem: ShowsData): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ShowsData, newItem: ShowsData): Boolean {
            return oldItem == newItem
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResultViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterResultBinding.inflate(inflater, parent, false)
        return ResultViewHolder(binding)
    }


    override fun onBindViewHolder(holder: ResultViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }


    fun setonResultClickListener(callback: IResult) {
        mCallback = callback

    }

    interface IResult {
        fun onResultClick(position: Int, id: Int?)
    }
}
