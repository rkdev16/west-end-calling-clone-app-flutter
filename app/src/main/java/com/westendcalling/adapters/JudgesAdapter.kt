package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterJudgesBinding
import com.westendcalling.models.TestingResModel

class JudgesAdapter : RecyclerView.Adapter<JudgesAdapter.AdapterJudgesViewHolder>() {

    val data = arrayListOf(
        TestingResModel("Mike"),
        TestingResModel("Julee"),
        TestingResModel("Max"),
    )

    inner class AdapterJudgesViewHolder(private val binding : AdapterJudgesBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(testingResModel: TestingResModel){
            binding.tvName.text = testingResModel.testing
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterJudgesViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterJudgesBinding.inflate(inflater,parent,false)
        return AdapterJudgesViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return  data.size
    }

    override fun onBindViewHolder(holder: AdapterJudgesViewHolder, position: Int) {
        holder.bindView(data[position])
    }





}