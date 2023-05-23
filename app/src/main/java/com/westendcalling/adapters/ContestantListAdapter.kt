package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterContenstantListBinding
import com.westendcalling.models.TestingResModel

class ContestantListAdapter : RecyclerView.Adapter<ContestantListAdapter.ContestantListViewHolder>() {
private var mCallback : ContestantListAdapter.ISelectContestant?=null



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


        binding.root.setOnClickListener {
            toggleSelectedPosition()
            mCallback?.onSelectContestant(adapterPosition)
        }

    }

    private fun toggleSelectedPosition() {
        if (!binding.tvName.isSelected) {
            binding.ivCheck.visibility = View.VISIBLE
            binding.tvName.isSelected = true

        } else {
            binding.ivCheck.visibility = View.GONE
            binding.tvName.isSelected = false
        }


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

    fun notifySelectedItem(position: Int, status : Boolean){
        val  list = data.toMutableList()
        //list[position].isSelected = status
    //    submitList(list)
        notifyDataSetChanged()


    }


    fun setOnSelectedListener(callback :ISelectContestant ){
        mCallback = callback

    }
    interface ISelectContestant{
        fun onSelectContestant(position: Int)

    }
}