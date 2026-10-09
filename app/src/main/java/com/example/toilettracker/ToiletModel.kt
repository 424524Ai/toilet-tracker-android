package com.example.toilettracker

data class ToiletModel (
    var id: Long = 0L,
    var name: String = "",
    var description: String = "",
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    var openingHours: String = ""
)