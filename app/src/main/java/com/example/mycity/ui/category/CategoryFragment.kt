package com.example.mycity.ui.category

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycity.R
import com.example.mycity.databinding.FragmentCategoryBinding
import com.example.mycity.viewmodel.CityViewModel

class CategoryFragment : Fragment(R.layout.fragment_category) {

    private var _binding: FragmentCategoryBinding? = null
    private val binding: FragmentCategoryBinding
        get() = _binding!!

    private val viewModel: CityViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCategoryBinding.bind(view)

        val categoryId = requireArguments().getString(ARG_CATEGORY_ID) ?: return
        val category = viewModel.getCategory(categoryId) ?: return
        val places = viewModel.getPlaces(categoryId)

        requireActivity().title = getString(category.titleRes)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.adapter = PlaceAdapter(places) { place ->
            findNavController().navigate(
                R.id.detailsFragment,
                bundleOf("placeId" to place.id)
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private companion object {
        const val ARG_CATEGORY_ID = "categoryId"
    }
}
