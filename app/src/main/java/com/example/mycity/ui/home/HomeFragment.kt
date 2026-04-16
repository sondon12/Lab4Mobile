package com.example.mycity.ui.home

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mycity.R
import com.example.mycity.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding: FragmentHomeBinding
        get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        binding.buttonOpenCategories.setOnClickListener {
            findNavController().navigate(R.id.categoriesFragment)
        }
        binding.buttonOpenAbout.setOnClickListener {
            findNavController().navigate(R.id.aboutFragment)
        }
        binding.buttonAttractions.setOnClickListener { openCategory("attractions") }
        binding.buttonParks.setOnClickListener { openCategory("parks") }
        binding.buttonCoffee.setOnClickListener { openCategory("coffee") }
        binding.buttonMalls.setOnClickListener { openCategory("malls") }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun openCategory(categoryId: String) {
        findNavController().navigate(
            R.id.categoryFragment,
            bundleOf("categoryId" to categoryId)
        )
    }
}
