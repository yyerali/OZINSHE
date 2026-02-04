package com.emsiteam.ozinshe.presentation.onboarding

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.emsiteam.ozinshe.data.OnboardingModel
import com.emsiteam.ozinshe.databinding.ItemViewpagerOnboardingBinding

class OnboadingAdaptor(): RecyclerView.Adapter<OnboadingAdaptor.OnboardingViewHolder>() {

    private val onboardingModelList = mutableListOf<OnboardingModel>()
    fun submitList(list: List<OnboardingModel>){
        onboardingModelList.clear()
        onboardingModelList.addAll(list)
        notifyDataSetChanged()


    }
    inner class OnboardingViewHolder(private val binding:ItemViewpagerOnboardingBinding):RecyclerView.ViewHolder(binding.root){
        fun bindItem(onboardingModel: OnboardingModel){
            binding.tvTitleOnboarding.text = onboardingModel.title
            binding.imgTvOnboarding.setImageResource(onboardingModel.imageId)
            binding.tvDescriptionOnboarding.text = onboardingModel.description
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        return OnboardingViewHolder(ItemViewpagerOnboardingBinding.inflate(LayoutInflater.from(parent.context),parent, false))
    }

    override fun getItemCount(): Int {
        return onboardingModelList.size
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bindItem(onboardingModelList[position])
    }
}