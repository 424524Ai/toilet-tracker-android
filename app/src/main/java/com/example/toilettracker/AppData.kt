package com.example.toilettracker
import android.content.Context
import java.io.File

object AppData {
    lateinit var toilets: ToiletMemStore
        private set

    // Initializes the store with a JSON file in app-private storage.
    fun initialize(context: Context) {
        val file = File(
            context.filesDir,
            "toilets.json"
        )

        toilets = ToiletMemStore(file)
    }
}