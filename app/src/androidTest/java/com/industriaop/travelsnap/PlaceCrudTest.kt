package com.industriaop.travelsnap

import android.os.SystemClock
import android.widget.EditText
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.industriaop.travelsnap.domain.model.PlaceCategory
import com.industriaop.travelsnap.domain.model.Province
import com.industriaop.travelsnap.ui.form.PlaceFormActivity
import com.industriaop.travelsnap.util.labelRes
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PlaceCrudTest {
    private val app = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext as TravelSnapApp
    private val repository = app.placeRepository

    private fun waitUntil(condition: () -> Boolean) {
        val deadline = SystemClock.uptimeMillis() + 10000
        while (!condition()) {
            if (SystemClock.uptimeMillis() > deadline) fail("Database operation timed out")
            SystemClock.sleep(100)
        }
    }

    @Test
    fun formSearchUpdateAndDelete() {
        val name = "CRUD Test ${System.currentTimeMillis()}"
        var id = 0L
        try {
            ActivityScenario.launch(PlaceFormActivity::class.java).use { scenario ->
                scenario.onActivity {
                    it.findViewById<EditText>(R.id.etName).setText(name)
                    it.findViewById<EditText>(R.id.etDescription).setText("Database UI test")
                    it.findViewById<EditText>(R.id.etLatitude).setText("9.97")
                    it.findViewById<EditText>(R.id.etLongitude).setText("-83.85")
                    it.findViewById<MaterialAutoCompleteTextView>(R.id.acCategory)
                        .setText(it.getString(PlaceCategory.VOLCANO.labelRes()), false)
                    it.findViewById<MaterialAutoCompleteTextView>(R.id.acProvince)
                        .setText(it.getString(Province.CARTAGO.labelRes()), false)
                }
                onView(withId(R.id.btnSave)).perform(click())
                waitUntil {
                    id = runBlocking { repository.getPlaces().firstOrNull { it.name == name }?.id ?: 0 }
                    id != 0L
                }
            }
            ActivityScenario.launch(PlaceFormActivity::class.java).use { scenario ->
                scenario.onActivity { it.findViewById<EditText>(R.id.etSearchPlaceId).setText(id.toString()) }
                onView(withId(R.id.btnSearchPlace)).perform(scrollTo(), click())
                waitUntil {
                    var loaded = false
                    scenario.onActivity { loaded = it.findViewById<EditText>(R.id.etName).text.toString() == name }
                    loaded
                }
                scenario.onActivity {
                    assertTrue(it.findViewById<TextView>(R.id.tvEditingPlaceId).text.toString().contains(id.toString()))
                    it.findViewById<EditText>(R.id.etName).setText("Updated $name")
                }
                onView(withId(R.id.btnSave)).perform(click())
                onView(withId(android.R.id.button2)).perform(click())
                assertEquals(name, runBlocking { repository.getPlaceById(id)!!.name })
                onView(withId(R.id.btnSave)).perform(click())
                onView(withId(android.R.id.button1)).perform(click())
                waitUntil { runBlocking { repository.getPlaceById(id)?.name == "Updated $name" } }
            }
            ActivityScenario.launch<PlaceFormActivity>(PlaceFormActivity.newIntent(app, id)).use { scenario ->
                waitUntil {
                    var loaded = false
                    scenario.onActivity { loaded = it.findViewById<EditText>(R.id.etName).text.toString() == "Updated $name" }
                    loaded
                }
                onView(withId(R.id.btnDeletePlace)).perform(click())
                onView(withId(android.R.id.button2)).perform(click())
                assertNotNull(runBlocking { repository.getPlaceById(id) })
                onView(withId(R.id.btnDeletePlace)).perform(click())
                onView(withId(android.R.id.button1)).perform(click())
                waitUntil { runBlocking { repository.getPlaceById(id) == null } }
            }
        } finally {
            if (id != 0L) runBlocking { repository.deletePlace(id) }
        }
    }
}
