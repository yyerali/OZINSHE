package com.emsiteam.ozinshe.presentation.onboarding

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.emsiteam.ozinshe.R
import com.emsiteam.ozinshe.data.OnboardingInfoList
import com.emsiteam.ozinshe.databinding.FragmentOnboardingBinding


class OnboardingFragment : Fragment() {

    private lateinit var binding: FragmentOnboardingBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentOnboardingBinding.inflate(layoutInflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = OnboadingAdaptor()
        adapter.submitList(OnboardingInfoList.onboardingModelList)
        binding.viewPager2OnboardingFragment.adapter = adapter
        val viewPagerCallback = object: ViewPager2.OnPageChangeCallback(){
            override fun onPageSelected(position:Int){
                super.onPageSelected(position)
                if (position == OnboardingInfoList.onboardingModelList.size -1){
                    binding.btnSkipOnboardingFragment.visibility=View.INVISIBLE
                    binding.btnNextOnboardingFragment.visibility=View.VISIBLE
                } else {
                    binding.btnSkipOnboardingFragment.visibility=View.VISIBLE
                    binding.btnNextOnboardingFragment.visibility=View.INVISIBLE
                }
            }
        }

        binding.dotsIndicator.setViewPager2(binding.viewPager2OnboardingFragment)
        binding.viewPager2OnboardingFragment.registerOnPageChangeCallback(viewPagerCallback)

        binding.btnNextOnboardingFragment.setOnClickListener{
            findNavController().navigate(R.id.action_onboardingFragment_to_loginFragment)
        }

        binding.btnSkipOnboardingFragment.setOnClickListener{
            val lastItemIndex = OnboardingInfoList.onboardingModelList.size - 1
            binding.viewPager2OnboardingFragment.setCurrentItem(lastItemIndex, true)
        }

    }

}