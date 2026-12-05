package com.industriaop.travelsnap.data.local

import com.industriaop.travelsnap.domain.model.Place
import com.industriaop.travelsnap.domain.model.PlaceFilter
import com.industriaop.travelsnap.domain.model.SortOrder
import com.industriaop.travelsnap.domain.repository.PlaceRepository
import com.industriaop.travelsnap.util.TextUtils

class PlaceRoomRepository(private val dao: PlaceDao) : PlaceRepository {
    override suspend fun getPlaces(filter: PlaceFilter): List<Place> {
        val places = dao.getPlaces().map { it.toDomain() }
        val query = TextUtils.normalize(filter.query)
        val filtered = places.filter { place ->
            (query.isEmpty() || TextUtils.normalize(place.name).contains(query)) &&
                (filter.category == null || place.category == filter.category) &&
                (filter.province == null || place.province == filter.province) &&
                (!filter.onlyFavorites || place.isFavorite)
        }
        val byName = compareBy<Place> { TextUtils.normalize(it.name) }
        return when (filter.sortOrder) {
            SortOrder.NAME_ASC -> filtered.sortedWith(byName)
            SortOrder.NAME_DESC -> filtered.sortedWith(byName.reversed())
        }
    }

    override suspend fun getPlaceById(id: Long): Place? = dao.getPlaceById(id)?.toDomain()
    override suspend fun addPlace(place: Place): Long = dao.addPlace(place.toEntity())
    override suspend fun updatePlace(place: Place) = dao.updatePlace(place.toEntity())
    override suspend fun deletePlace(id: Long) = dao.deletePlace(id)
    override suspend fun toggleFavorite(id: Long) = dao.toggleFavorite(id)
}
