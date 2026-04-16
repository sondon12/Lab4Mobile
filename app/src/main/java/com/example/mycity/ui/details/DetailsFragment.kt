package com.example.mycity.ui.details
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import android.view.animation.DecelerateInterpolator
import androidx.core.os.bundleOf
import com.example.mycity.R
import com.example.mycity.databinding.FragmentDetailsBinding
import com.example.mycity.viewmodel.CityViewModel
import androidx.navigation.navOptions

class DetailsFragment : Fragment(R.layout.fragment_details) {

    private var _binding: FragmentDetailsBinding? = null
    private val binding: FragmentDetailsBinding
        get() = _binding!!

    private val viewModel: CityViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDetailsBinding.bind(view)

        val placeId = requireArguments().getString(ARG_PLACE_ID) ?: return
        val place = viewModel.getPlace(placeId) ?: run {
            findNavController().navigateUp()
            return
        }
        val category = viewModel.getCategory(place.categoryId)

        requireActivity().title = getString(place.titleRes)

        binding.textCategory.setText(category?.titleRes ?: R.string.menu_categories)
        binding.textTitle.setText(place.titleRes)
        binding.textDesc.setText(place.descriptionRes)
        binding.textCategory.setOnClickListener {
            category?.let { cat ->
                findNavController().navigate(
                    R.id.categoryFragment,
                    bundleOf("categoryId" to cat.id),
                    navOptions {
                        popUpTo(R.id.categoriesFragment) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                )
            }
        }

        binding.apply {
            imageDetails.setImageResource(place.imageRes)
            imageDetails.alpha = 0f
            imageDetails.animate()
                .alpha(1f)
                .setDuration(600)
                .setInterpolator(DecelerateInterpolator())
                .start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private companion object {
        const val ARG_PLACE_ID = "placeId"
    }
}