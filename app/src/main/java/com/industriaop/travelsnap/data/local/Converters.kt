package com.industriaop.travelsnap.data.local

import androidx.room.TypeConverter
import com.industriaop.travelsnap.domain.model.PlaceCategory
import com.industriaop.travelsnap.domain.model.Province
import org.json.JSONArray

class Converters {
    @TypeConverter
    fun fromCategory(value: PlaceCategory): String = value.name

    @TypeConverter
    fun toCategory(value: String): PlaceCategory = PlaceCategory.valueOf(value)

    @TypeConverter
    fun fromProvince(value: Province): String = value.name

    @TypeConverter
    fun toProvince(value: String): Province = Province.valueOf(value)

    @TypeConverter
    fun fromPhotoUris(value: List<String>): String = JSONArray(value).toString()

    @TypeConverter
    fun toPhotoUris(value: String): List<String> {
        val array = JSONArray(value)
        val photos = mutableListOf<String>()
        for (index in 0 until array.length()) photos.add(array.getString(index))
        return photos
    }
}
