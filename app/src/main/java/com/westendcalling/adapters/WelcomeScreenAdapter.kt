package com.westendcalling.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.westendcalling.databinding.AdapterWelcomeScreenBinding
import com.westendcalling.models.WelcomeScreenModel

class WelcomeScreenAdapter(val tabs : ArrayList<WelcomeScreenModel>) : RecyclerView.Adapter<WelcomeScreenAdapter.WelcomeScreenViewHolder>() {


    inner class WelcomeScreenViewHolder(private val binding : AdapterWelcomeScreenBinding):RecyclerView.ViewHolder(binding.root){
        fun bindView(welcomeScreenModel: WelcomeScreenModel){
            binding.ivImage.setImageResource(welcomeScreenModel.image)
            binding.tvTitle.text = welcomeScreenModel.description
            binding.tvDescription.text = welcomeScreenModel.subDiscription
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WelcomeScreenViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AdapterWelcomeScreenBinding.inflate(inflater,parent,false)
        return WelcomeScreenViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WelcomeScreenViewHolder, position: Int) {
      holder.bindView(tabs[position])
    }

    override fun getItemCount(): Int {
        return tabs.size
    }

}