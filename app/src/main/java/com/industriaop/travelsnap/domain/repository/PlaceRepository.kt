package com.industriaop.travelsnap.domain.repository

import com.industriaop.travelsnap.domain.model.Place
import com.industriaop.travelsnap.domain.model.PlaceFilter

/** Basic place operations used by the TravelSnap activities. */
interface PlaceRepository {
    suspend fun getPlaces(filter: PlaceFilter = PlaceFilter()): List<Place>
    suspend fun getPlaceById(id: Long): Place?
    suspend fun addPlace(place: Place): Long
    suspend fun updatePlace(place: Place)
    suspend fun deletePlace(id: Long)
    suspend fun toggleFavorite(id: Long)
}
