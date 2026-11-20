package com.example.toilettracker

import timber.log.Timber
import java.util.concurrent.atomic.AtomicLong

class ToiletMemStore {
    private val toilets = ArrayList<ToiletModel>()
    private val lastId = AtomicLong(0L) // Keeps track of the last ID used.

    fun findAll(): List<ToiletModel> {
        return toilets
    }

    fun create(toilet: ToiletModel){
        toilet.validate()
        toilet.id = lastId.incrementAndGet()
        toilets.add(toilet.copy())
        Timber.d("Toilet stored: id = ${toilet.id}")
    }

    fun findOne(id: Long): ToiletModel? {
        return toilets.find{toilet -> toilet.id == id}
    }

    fun update(toilet: ToiletModel): Boolean {
        toilet.validate()
        val foundToilet = findOne(toilet.id)

        return if (foundToilet != null){
            foundToilet.name = toilet.name
            foundToilet.description = toilet.description
            foundToilet.latitude = toilet.latitude
            foundToilet.longitude = toilet.longitude
            foundToilet.openingHours = toilet.openingHours

            // Update the associated image URI.
            foundToilet.imageUri = toilet.imageUri

            Timber.d("Toilet updated: id = ${foundToilet.id}")
            true
        } else {
            false
        }
    }

    fun delete(id: Long): Boolean {
        val foundToilet = findOne(id)

        return if (foundToilet != null){
            toilets.remove(foundToilet)
            Timber.d("Toilet deleted successfully: id = ${foundToilet.id}")
            true
        } else {
            false
        }
    }
}