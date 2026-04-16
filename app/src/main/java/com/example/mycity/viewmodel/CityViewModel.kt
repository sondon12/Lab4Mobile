package com.example.mycity.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mycity.data.repository.CityRepository

class CityViewModel : ViewModel() {

    fun getCategories() = CityRepository.categories

    fun getCategory(categoryId: String) =
        CityRepository.getCategoryById(categoryId)

    fun getPlaces(categoryId: String) =
        CityRepository.getPlacesByCategory(categoryId)

    fun getPlace(id: String) =
        CityRepository.getPlaceById(id)
}
