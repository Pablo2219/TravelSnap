package com.industriaop.travelsnap.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.industriaop.travelsnap.domain.model.Place
import com.industriaop.travelsnap.domain.model.PlaceCategory
import com.industriaop.travelsnap.domain.model.Province

@Entity(tableName = "places")
data class PlaceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String,
    val category: PlaceCategory,
    val province: Province,
    val latitude: Double,
    val longitude: Double,
    val photoUris: List<String>,
    val isFavorite: Boolean,
    val createdAt: Long
)

fun PlaceEntity.toDomain(): Place = Place(id, name, description, category, province,
    latitude, longitude, photoUris, isFavorite, createdAt)

fun Place.toEntity(): PlaceEntity = PlaceEntity(id, name, description, category, province,
    latitude, longitude, photoUris, isFavorite, createdAt)
