package com.example.mycity.ui.category

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycity.R
import com.example.mycity.databinding.FragmentCategoriesBinding
import com.example.mycity.viewmodel.CityViewModel
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels


class CategoriesFragment : Fragment(R.layout.fragment_categories) {
    private val binding: FragmentCategoriesBinding
        get() = _binding!!
    private var _binding: FragmentCategoriesBinding? = null


    private val viewModel: CityViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCategoriesBinding.bind(view)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.adapter = CategoryAdapter(viewModel.getCategories()) { category ->
            findNavController().navigate(
                R.id.categoryFragment,
                bundleOf("categoryId" to category.id)
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
