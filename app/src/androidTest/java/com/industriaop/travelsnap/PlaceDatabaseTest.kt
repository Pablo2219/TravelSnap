package com.industriaop.travelsnap

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.industriaop.travelsnap.data.local.AppDatabase
import com.industriaop.travelsnap.data.local.PlaceRoomRepository
import com.industriaop.travelsnap.domain.model.Place
import com.industriaop.travelsnap.domain.model.PlaceCategory
import com.industriaop.travelsnap.domain.model.PlaceFilter
import com.industriaop.travelsnap.domain.model.Province
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PlaceDatabaseTest {
    @Test
    fun crudSurvivesClosingDatabase() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "travelsnap_test_database"
        context.deleteDatabase(name)
        var database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()
        try {
            var repository = PlaceRoomRepository(database.placeDao())
            val place = Place(name = "Volcán Irazú", description = "Visita al parque",
                category = PlaceCategory.VOLCANO, province = Province.CARTAGO,
                latitude = 9.97, longitude = -83.85, isFavorite = true,
                photoUris = listOf("content://photos/one", "content://photos/two?q=1,2"))
            val id = repository.addPlace(place)
            database.close()
            database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()
            repository = PlaceRoomRepository(database.placeDao())
            assertEquals(place.copy(id = id), repository.getPlaceById(id))
            assertEquals(listOf(id), repository.getPlaces(PlaceFilter(query = "irazu",
                province = Province.CARTAGO, onlyFavorites = true)).map { it.id })
            repository.updatePlace(place.copy(id = id, name = "Irazú actualizado"))
            repository.toggleFavorite(id)
            database.close()
            database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()
            repository = PlaceRoomRepository(database.placeDao())
            assertEquals("Irazú actualizado", repository.getPlaceById(id)!!.name)
            assertFalse(repository.getPlaceById(id)!!.isFavorite)
            repository.deletePlace(id)
            database.close()
            database = Room.databaseBuilder(context, AppDatabase::class.java, name).build()
            repository = PlaceRoomRepository(database.placeDao())
            assertNull(repository.getPlaceById(id))
            assertTrue(repository.getPlaces().isEmpty())
        } finally {
            database.close()
            context.deleteDatabase(name)
        }
    }
}
