package com.example.toilettracker.models

import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import timber.log.Timber
import java.io.File
import java.util.concurrent.atomic.AtomicLong

class ToiletMemStore (private val file: File){
    private val toilets = ArrayList<ToiletModel>()
    private val lastId = AtomicLong(0L) // Keeps track of the last ID used.

    // Converts toilet records to and from readable JSON.
    private val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()

    // Restores saved records when the store is created.
    init {
        load()
    }

    // Loads saved toilet records from the JSON file.
    private fun load() {
        if (!file.exists()) return

        val type = object : TypeToken<ArrayList<ToiletModel>>() {}.type

        val loaded: ArrayList<ToiletModel> =
            gson.fromJson(file.readText(), type) ?: arrayListOf()

        toilets.clear()
        toilets.addAll(loaded)

        lastId.set(toilets.maxOfOrNull { it.id } ?: 0L)
    }

    // Saves all toilet records to the local JSON file.
    private fun save() {
        file.parentFile?.mkdirs()
        file.writeText(gson.toJson(toilets))
    }
    fun findAll(): List<ToiletModel> {
        return toilets
    }

    fun create(toilet: ToiletModel){
        toilet.validate()
        toilet.id = lastId.incrementAndGet()
        toilets.add(toilet.copy())
        save()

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

            save()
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
            save()
            Timber.d("Toilet deleted successfully: id = ${foundToilet.id}")
            true
        } else {
            false
        }
    }
}