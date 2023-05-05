package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterContestantBinding
import com.westendcalling.models.TestingResModel

class ContestantAdapter: RecyclerView.Adapter<ContestantAdapter.AdapterContestantViewHolder>() {

    val data = arrayListOf(
        TestingResModel("Mike"),
        TestingResModel("Julee"),
        TestingResModel("Max"),
        TestingResModel("Merry"),
        TestingResModel("Minni"),
        TestingResModel("Mike"),
    )

    inner class AdapterContestantViewHolder(private val binding : AdapterContestantBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(testingResModel: TestingResModel){
            binding.tvName.text = testingResModel.testing
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterContestantViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterContestantBinding.inflate(inflater,parent,false)
        return AdapterContestantViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return  data.size
    }

    override fun onBindViewHolder(holder: AdapterContestantViewHolder, position: Int) {
        holder.bindView(data[position])
    }







}