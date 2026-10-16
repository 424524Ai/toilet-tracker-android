package com.example.toilettracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber
class AddEditActivity : AppCompatActivity() {
    private lateinit var nameInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var latitudeInput: EditText
    private lateinit var longitudeInput: EditText

    private lateinit var openingHoursInput: EditText
    private var editingId: Long? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load UI from XML
        setContentView(R.layout.activity_add_edit)

        // Connect EditTexts to XML views
        nameInput = findViewById(R.id.nameInput)
        descriptionInput = findViewById(R.id.descriptionInput)
        latitudeInput = findViewById(R.id.latitudeInput)
        longitudeInput = findViewById(R.id.longitudeInput)
        openingHoursInput = findViewById(R.id.openingHoursInput)

        // Connect buttons to XML views
        val saveButton = findViewById<Button>(R.id.saveButton)
        val cancelButton = findViewById<Button>(R.id.cancelButton)

        saveButton.setOnClickListener {
            saveToilet()
        }

        cancelButton.setOnClickListener {
            finish()
        }

        // Check whether we are editing an existing toilet
        editingId = intent.getLongExtra("id", -1L)
        if (editingId != -1L){
            loadExistingToilet(editingId!!)
        }
    }

    private fun loadExistingToilet(id: Long) {

        val toilet = AppData.toilets.findOne(id)

        if (toilet == null) {
            Toast.makeText(
                this,
                "Toilet not found",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        nameInput.setText(toilet.name)
        descriptionInput.setText(toilet.description)
        latitudeInput.setText(toilet.latitude.toString())
        longitudeInput.setText(toilet.longitude.toString())
        openingHoursInput.setText(toilet.openingHours)
    }

    private fun saveToilet() {

        val name = nameInput.text.toString().trim()
        val description = descriptionInput.text.toString().trim()
        val openingHours = openingHoursInput.text.toString().trim()

        if (name.isEmpty()) {
            nameInput.error = "Name is required"
            return
        }

        if(openingHours.isEmpty()){
            openingHoursInput.error = "Opening hours are required"
            return
        }

        val latitude = latitudeInput.text.toString().toDoubleOrNull()

        if (latitude == null) {
            latitudeInput.error = "Enter a valid number"
            return
        }

        val longitude = longitudeInput.text.toString().toDoubleOrNull()

        if (longitude == null) {
            longitudeInput.error = "Enter a valid number"
            return
        }

        if (!latitude.isFinite() || latitude !in -90.0..90.0) {
            latitudeInput.error = "Latitude must be between -90 and 90"
            return
        }

        if (!longitude.isFinite() || longitude !in -180.0..180.0) {
            longitudeInput.error = "Longitude must be between -180 and 180"
            return
        }

        if (editingId == null || editingId == -1L) {

            val toilet = ToiletModel(
                name = name,
                description = description,
                latitude = latitude,
                longitude = longitude,
                openingHours = openingHours
            )

            AppData.toilets.create(toilet)
            Timber.d("Toilet created successfully")

            Toast.makeText(
                this,
                "Toilet created",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            val toilet = ToiletModel(
                id = editingId!!,
                name = name,
                description = description,
                latitude = latitude,
                longitude = longitude,
                openingHours = openingHours
            )

            AppData.toilets.update(toilet)
            Timber.d("Toilet updated successfully")

            Toast.makeText(
                this,
                "Toilet updated",
                Toast.LENGTH_SHORT
            ).show()
        }

        finish()
    }
}