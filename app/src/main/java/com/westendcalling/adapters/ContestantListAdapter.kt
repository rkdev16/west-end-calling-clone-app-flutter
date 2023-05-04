package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterContenstantListBinding
import com.westendcalling.models.TestingResModel

class ContestantListAdapter : RecyclerView.Adapter<ContestantListAdapter.ContestantListViewHolder>() {

    val data = arrayListOf(
        TestingResModel("Mike"),
        TestingResModel("Julee"),
        TestingResModel("Max"),
        TestingResModel("Merry"),
        TestingResModel("Minni"),
        TestingResModel("Mike"),
    )

inner class ContestantListViewHolder(private val binding : AdapterContenstantListBinding) : RecyclerView.ViewHolder(binding.root){
    fun bindView(testingResModel: TestingResModel){
        binding.tvName.text = testingResModel.testing
    }


}

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContestantListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterContenstantListBinding.inflate(inflater,parent,false)
        return ContestantListViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return  data.size
    }

    override fun onBindViewHolder(holder: ContestantListViewHolder, position: Int) {
        holder.bindView(data[position])
    }


}