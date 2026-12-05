package com.industriaop.travelsnap.util

import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.industriaop.travelsnap.R
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

fun AppCompatActivity.runDatabaseAction(action: suspend () -> Unit): Job {
    return lifecycleScope.launch {
        try {
            action()
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            Log.e("TravelSnap", "Database operation failed", exception)
            Toast.makeText(this@runDatabaseAction, R.string.msg_database_error, Toast.LENGTH_LONG).show()
        }
    }
}
