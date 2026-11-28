// Handles application initialization and navigation decisions.
package com.example.toilettracker.views.main

import com.example.toilettracker.main.AppData

class MainPresenter(private val view: MainView) {

    // Initialize the application's data storage.
    fun doInitialize() {
        AppData.initialize(view)
    }

    // Navigate to the toilet list.
    fun doViewToilets() {
        view.navigateToToiletList()
    }

    // Navigate to the add toilet screen.
    fun doAddToilet() {
        view.navigateToAddToilet()
    }
}