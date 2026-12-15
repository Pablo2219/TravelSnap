package com.industriaop.travelsnap.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.industriaop.travelsnap.TravelSnapApp
import com.industriaop.travelsnap.domain.model.Place
import com.industriaop.travelsnap.domain.model.PlaceFilter
import com.industriaop.travelsnap.domain.repository.PlaceRepository

class PlaceViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PlaceRepository = (application as TravelSnapApp).placeRepository

    suspend fun getPlaces(filter: PlaceFilter = PlaceFilter()) = repository.getPlaces(filter)

    suspend fun getPlaceById(id: Long) = repository.getPlaceById(id)

    suspend fun addPlace(place: Place) = repository.addPlace(place)

    suspend fun updatePlace(place: Place) = repository.updatePlace(place)

    suspend fun deletePlace(id: Long) = repository.deletePlace(id)

    suspend fun toggleFavorite(id: Long) = repository.toggleFavorite(id)
}
