package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.databinding.AdapterHomeShowsBinding
import com.westendcalling.databinding.AdapterResultBinding
import com.westendcalling.models.TestingResModel

class ResultAdapter  : RecyclerView.Adapter<ResultAdapter.ResultViewHolder>() {
private var mCallback : ResultAdapter.IResult?=null
    val data = arrayListOf(
        TestingResModel("Manchester Heat 1"),
        TestingResModel("Manchester Heat 2"),
        TestingResModel("Manchester Heat 3"),
        TestingResModel("Manchester Heat 4"),
        TestingResModel("Manchester Heat 5"),
    )


    inner class ResultViewHolder(private val binding: AdapterResultBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindView(testingResModel: TestingResModel) {
            binding.tvShowsName.text = testingResModel.testing

            binding.btResult.setSafeOnClickListener {
                mCallback?.onResultClick(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResultViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterResultBinding.inflate(inflater, parent, false)
        return ResultViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return data.size
    }

    override fun onBindViewHolder(holder: ResultViewHolder, position: Int) {
        holder.bindView(data[position])
    }




    fun setonResultClickListener(callback : IResult){
        mCallback = callback

    }
    interface IResult{
        fun onResultClick(position: Int)
    }
}
