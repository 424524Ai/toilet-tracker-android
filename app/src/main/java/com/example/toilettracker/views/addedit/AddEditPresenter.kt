// Handles toilet form validation, editing state and data operations.
package com.example.toilettracker.views.addedit

import android.net.Uri
import com.example.toilettracker.main.AppData
import com.example.toilettracker.models.ToiletModel
import timber.log.Timber

class AddEditPresenter(private val view: AddEditView) {
    // Stores the ID of the toilet being edited.
    private var editingId: Long? = null

    // Stores the URI of the selected image.
    private var selectedImageUri: Uri? = null

    // Initialize the form in add or edit mode.
    fun doInitialize(id: Long) {
        editingId = if (id == -1L) null else id

        editingId?.let {
            doLoadExistingToilet(it)
        }
    }

    // Load an existing toilet and display its data.
    private fun doLoadExistingToilet(id: Long) {
        val toilet = AppData.toilets.findOne(id)

        if (toilet == null) {
            view.showMessage("Toilet not found")
            view.navigateBack()
            return
        }

        selectedImageUri = toilet.imageUri?.let {
            Uri.parse(it)
        }

        view.showToilet(toilet)
        view.showImage(selectedImageUri)
    }

    // Request the system image picker.
    fun doSelectImage() {
        view.openImagePicker()
    }

    // Store and display the selected image.
    fun doImageSelected(uri: Uri) {
        selectedImageUri = uri
        view.showImage(uri)
    }

    // Validate existing coordinates before opening the map.
    fun doSelectLocation(
        latitudeText: String,
        longitudeText: String
    ) {
        val latitude = latitudeText.trim().toDoubleOrNull()
        val longitude = longitudeText.trim().toDoubleOrNull()

        if (latitude != null && longitude != null &&
            latitude in -90.0..90.0 &&
            longitude in -180.0..180.0
        ) {
            view.openMapPicker(latitude, longitude)
        } else {
            view.openMapPicker(null, null)
        }
    }

    // Display coordinates returned by the map picker.
    fun doLocationSelected(
        latitude: Double,
        longitude: Double
    ) {
        view.showLocation(latitude, longitude)
    }

    // Validate the form and create or update a toilet.
    fun doSaveToilet(
        nameText: String,
        descriptionText: String,
        latitudeText: String,
        longitudeText: String,
        openingTime: String,
        closingTime: String
    ) {
        val name = nameText.trim()
        val description = descriptionText.trim()

        if (name.isEmpty()) {
            view.showNameError("Name is required")
            return
        }

        val openingHours = "$openingTime - $closingTime"

        val latitude = latitudeText.toDoubleOrNull()

        if (latitude == null) {
            view.showLatitudeError("Enter a valid number")
            return
        }

        val longitude = longitudeText.toDoubleOrNull()

        if (longitude == null) {
            view.showLongitudeError("Enter a valid number")
            return
        }

        if (!latitude.isFinite() || latitude !in -90.0..90.0) {
            view.showLatitudeError(
                "Latitude must be between -90 and 90"
            )
            return
        }

        if (!longitude.isFinite() || longitude !in -180.0..180.0) {
            view.showLongitudeError(
                "Longitude must be between -180 and 180"
            )
            return
        }

        try {
            val id = editingId

            val toilet = ToiletModel(
                id = id ?: 0L,
                name = name,
                description = description,
                latitude = latitude,
                longitude = longitude,
                openingHours = openingHours,
                imageUri = selectedImageUri?.toString()
            )

            if (id == null) {
                AppData.toilets.create(toilet)

                Timber.d("Toilet created successfully")
                view.showMessage("Toilet created")
            } else {
                AppData.toilets.update(toilet)

                Timber.d("Toilet updated successfully")
                view.showMessage("Toilet updated")
            }

            view.navigateBack()

        } catch (e: IllegalArgumentException) {
            Timber.w(e, "Toilet validation failed")

            view.showMessage(
                e.message ?: "Please check the entered values.",
                longDuration = true
            )
        }
    }

    // Cancel the current operation and return.
    fun doCancel() {
        view.navigateBack()
    }
}