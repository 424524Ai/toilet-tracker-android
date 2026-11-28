package com.example.toilettracker.models

data class ToiletModel (
    var id: Long = 0L,
    var name: String = "",
    var description: String = "",
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    var openingHours: String = "",
    var imageUri: String? = null
) {
    // Validates the toilet name and geographic coordinates.
    fun validate() {
        require(name.isNotBlank()) {
            "Name must not be empty."
        }

        require(latitude.isFinite() && latitude in -90.0..90.0) {
            "Latitude must be between -90 and 90."
        }

        require(longitude.isFinite() && longitude in -180.0..180.0) {
            "Longitude must be between -180 and 180."
        }
    }
}