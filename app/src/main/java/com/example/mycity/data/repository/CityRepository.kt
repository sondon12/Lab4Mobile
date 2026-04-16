package com.example.mycity.data.repository

import com.example.mycity.R
import com.example.mycity.data.model.Category
import com.example.mycity.data.model.Place

object CityRepository {

    val categories = listOf(
        Category(
            id = "attractions",
            titleRes = R.string.category_attractions,
            descriptionRes = R.string.category_attractions_desc,
            iconRes = R.drawable.ic_attractions
        ),
        Category(
            id = "parks",
            titleRes = R.string.category_parks,
            descriptionRes = R.string.category_parks_desc,
            iconRes = R.drawable.ic_park
        ),
        Category(
            id = "coffee",
            titleRes = R.string.category_coffee,
            descriptionRes = R.string.category_coffee_desc,
            iconRes = R.drawable.ic_coffee
        ),
        Category(
            id = "malls",
            titleRes = R.string.category_malls,
            descriptionRes = R.string.category_malls_desc,
            iconRes = R.drawable.ic_malls
        )
    )

    private val places = listOf(
        Place(
            id = "attractions_eiffel_tower",
            categoryId = "attractions",
            titleRes = R.string.attractions_eiffel_tower_title,
            descriptionRes = R.string.attractions_eiffel_tower_desc,
            iconRes = R.drawable.ic_attractions,
            imageRes = R.drawable.eiffel_tower
        ),
        Place(
            id = "attractions_musee_orsay_title",
            categoryId = "attractions",
            titleRes = R.string.attractions_musee_orsay_title,
            descriptionRes = R.string.attractions_musee_orsay_desc,
            iconRes = R.drawable.ic_attractions,
            imageRes = R.drawable.musee_orsay
        ),
        Place(
            id = "attractions_notre_dame",
            categoryId = "attractions",
            titleRes = R.string.attractions_notre_dame_title,
            descriptionRes = R.string.attractions_notre_dame_desc,
            iconRes = R.drawable.ic_attractions,
            imageRes = R.drawable.notre_dame
        ),
        Place(
            id = "attractions_sainte_chapelle",
            categoryId = "attractions",
            titleRes = R.string.attractions_sainte_chapelle_title,
            descriptionRes = R.string.attractions_sainte_chapelle_desc,
            iconRes = R.drawable.ic_attractions,
            imageRes = R.drawable.sainte_chapelle
        ),
        Place(
            id = "park_luxembourg",
            categoryId = "parks",
            titleRes = R.string.park_luxembourg_title,
            descriptionRes = R.string.park_luxembourg_desc,
            iconRes = R.drawable.ic_park,
            imageRes = R.drawable.park_luxembourg
        ),
        Place(
            id = "park_andre_citroen",
            categoryId = "parks",
            titleRes = R.string.park_andre_citroen_title,
            descriptionRes = R.string.park_andre_citroen_desc,
            iconRes = R.drawable.ic_park,
            imageRes = R.drawable.park_andre_citroen
        ),
        Place(
            id = "park_tuileries",
            categoryId = "parks",
            titleRes = R.string.park_tuileries_title,
            descriptionRes = R.string.park_tuileries_desc,
            iconRes = R.drawable.ic_park,
            imageRes = R.drawable.park_tuileries
        ),
        Place(
            id = "park_place_dauphine",
            categoryId = "parks",
            titleRes = R.string.park_place_dauphine_title,
            descriptionRes = R.string.park_place_dauphine_desc,
            iconRes = R.drawable.ic_park,
            imageRes = R.drawable.place_dauphine
        ),
        Place(
            id = "coffee_coutume_cafe_",
            categoryId = "coffee",
            titleRes = R.string.coffee_coutume_cafe_title,
            descriptionRes = R.string.coffee_coutume_cafe_desc,
            iconRes = R.drawable.ic_coffee,
            imageRes = R.drawable.coutume_cafe
        ),
        Place(
            id = "coffee_loutsa_torrefacteur",
            categoryId = "coffee",
            titleRes = R.string.coffee_loutsa_torrefacteur_title,
            descriptionRes = R.string.coffee_loutsa_torrefacteur_desc,
            iconRes = R.drawable.ic_coffee,
            imageRes = R.drawable.loutsa_torrefacteur
        ),
        Place(
            id = "coffee_ibrik_cafe",
            categoryId = "coffee",
            titleRes = R.string.coffee_ibrik_cafe_title,
            descriptionRes = R.string.coffee_ibrik_cafe_desc,
            iconRes = R.drawable.ic_coffee,
            imageRes = R.drawable.ibrik_cafe
        ),
        Place(
            id = "coffee_kape_cafe",
            categoryId = "coffee",
            titleRes = R.string.coffee_kape_cafe_title,
            descriptionRes = R.string.coffee_kape_cafe_desc,
            iconRes = R.drawable.ic_coffee,
            imageRes = R.drawable.cafe_kape
        ),
        Place(
            id = "mall_galeries_lafayette",
            categoryId = "malls",
            titleRes = R.string.mall_galeries_lafayette_title,
            descriptionRes = R.string.mall_galeries_lafayette_desc,
            iconRes = R.drawable.ic_malls,
            imageRes = R.drawable.galeries_lafayette
        ),
        Place(
            id = "malls_printemps_haussmann",
            categoryId = "malls",
            titleRes = R.string.malls_printemps_haussmann_title,
            descriptionRes = R.string.malls_printemps_haussmann_desc,
            iconRes = R.drawable.ic_malls,
            imageRes = R.drawable.printemps
        ),
        Place(
            id = "mall_bazar",
            categoryId = "malls",
            titleRes = R.string.mall_bazar_title,
            descriptionRes = R.string.mall_bazar_desc,
            iconRes = R.drawable.ic_malls,
            imageRes = R.drawable.bazar
        ),
        Place(
            id = "mall_forum_halles",
            categoryId = "malls",
            titleRes = R.string.mall_forum_halles_title,
            descriptionRes = R.string.mall_forum_halles_desc,
            iconRes = R.drawable.ic_malls,
            imageRes = R.drawable.forum_les_halles
        )
    )

    fun getCategoryById(id: String): Category? = categories.find { it.id == id }

    fun getPlacesByCategory(categoryId: String): List<Place> =
        places.filter { it.categoryId == categoryId }

    fun getPlaceById(id: String): Place? = places.find { it.id == id }
}
