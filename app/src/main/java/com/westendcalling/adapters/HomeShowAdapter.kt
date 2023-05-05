package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.chirp.utils.extentions.setSafeOnClickListener
import com.westendcalling.databinding.AdapterHomeShowsBinding
import com.westendcalling.models.TestingResModel

class HomeShowAdapter : RecyclerView.Adapter<HomeShowAdapter.HomeShowViewHolder>(){
private var mCallback : HomeShowAdapter.IShowInfo?=null


    val data = arrayListOf(
        TestingResModel("Manchester Heat 1"),
        TestingResModel("Manchester Heat 2"),
        TestingResModel("Manchester Heat 3"),
        TestingResModel("Manchester Heat 4"),
        TestingResModel("Manchester Heat 5"),
    )



    inner class HomeShowViewHolder(private val binding : AdapterHomeShowsBinding) : RecyclerView.ViewHolder(binding.root){
        fun bindView(testingResModel: TestingResModel){
            binding.tvShowsName.text = testingResModel.testing

        binding.btShowInfo.setSafeOnClickListener {
            mCallback?.onShowInfo(adapterPosition)
        }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeShowViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterHomeShowsBinding.inflate(inflater,parent,false)
        return HomeShowViewHolder(binding)
    }

    override fun getItemCount(): Int {
      return data.size
    }

    override fun onBindViewHolder(holder: HomeShowViewHolder, position: Int) {
        holder.bindView(data[position])
    }



    fun setonClickListener(callback : IShowInfo){
        mCallback = callback

    }
    interface IShowInfo{
        fun onShowInfo(position: Int)
    }
}