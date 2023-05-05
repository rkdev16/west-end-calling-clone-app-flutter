package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterJudgesBinding
import com.westendcalling.databinding.AdapterJudgesWinnnerScreenBinding
import com.westendcalling.models.TestingResModel

class WinnerScreenJudgesAdapter : RecyclerView.Adapter<WinnerScreenJudgesAdapter.WinnerScreenViewHolder>() {

    val data = arrayListOf(
        TestingResModel("Mike"),
        TestingResModel("Julee"),
        TestingResModel("Max"),
    )

    inner class WinnerScreenViewHolder(private val binding : AdapterJudgesWinnnerScreenBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(testingResModel: TestingResModel){
            binding.tvName.text = testingResModel.testing
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WinnerScreenViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterJudgesWinnnerScreenBinding.inflate(inflater,parent,false)
        return WinnerScreenViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return  data.size
    }

    override fun onBindViewHolder(holder: WinnerScreenViewHolder, position: Int) {
        holder.bindView(data[position])
    }




}