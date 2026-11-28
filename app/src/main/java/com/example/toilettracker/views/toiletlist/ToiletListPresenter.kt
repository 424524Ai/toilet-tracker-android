// Handles toilet list operations, filtering and user actions.
package com.example.toilettracker.views.toiletlist

import com.example.toilettracker.main.AppData
import com.example.toilettracker.models.ToiletModel
import timber.log.Timber

class ToiletListPresenter(private val view: ToiletListView) {
    // Load and filter toilet records by name.
    fun doFilterToilets(query: String) {
        val filteredToilets = AppData.toilets.findAll().filter { toilet ->
            toilet.name.contains(query, ignoreCase = true)
        }
        view.showToilets(filteredToilets)
    }

    // Open the selected toilet for editing.
    fun doEditToilet(toilet: ToiletModel) {
        Timber.d("Editing toilet id = ${toilet.id}")
        view.navigateToEditToilet(toilet.id)
    }

    // Request confirmation before deleting a toilet.
    fun doRequestDelete(toilet: ToiletModel) {
        Timber.d("Delete confirmation requested for toilet id = ${toilet.id}")
        view.showDeleteConfirmation(toilet)
    }

    // Delete the selected toilet and refresh the filtered list.
    fun doDeleteToilet(toilet: ToiletModel, query: String) {
        AppData.toilets.delete(toilet.id)
        Timber.d("Deleted toilet id = ${toilet.id}")

        doFilterToilets(query)
    }

    // Return to the previous screen.
    fun doReturn() {
        view.navigateBack()
    }
}