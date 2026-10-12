package com.example.toilettracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class AddEditActivity : AppCompatActivity() {
    private lateinit var nameInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var latitudeInput: EditText
    private lateinit var longitudeInput: EditText

    private lateinit var openingHoursInput: EditText
    private var editingId: Long? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createUserInterface()

        editingId = intent.getLongExtra("id", -1L)

        if (editingId != -1L) {
            loadExistingToilet(editingId!!)
        }
    }

    private fun createUserInterface() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 320, 32, 32)
        }

        nameInput = EditText(this).apply {
            hint = "Name"
        }

        descriptionInput = EditText(this).apply {
            hint = "Description"
        }

        latitudeInput = EditText(this).apply {
            hint = "Latitude"
            inputType =
                android.text.InputType.TYPE_CLASS_NUMBER or
                        android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL or
                        android.text.InputType.TYPE_NUMBER_FLAG_SIGNED
        }

        longitudeInput = EditText(this).apply {
            hint = "Longitude"
            inputType =
                android.text.InputType.TYPE_CLASS_NUMBER or
                        android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL or
                        android.text.InputType.TYPE_NUMBER_FLAG_SIGNED
        }

        openingHoursInput = EditText(this).apply {
            hint = "Opening Hours (e.g. 09:00 - 18:00)"
        }

        val saveButton = Button(this).apply {
            text = "Save"

            setOnClickListener {
                saveToilet()
            }
        }

        val cancelButton = Button(this).apply {
            text = "Cancel"

            setOnClickListener {
                finish()
            }
        }

        root.addView(nameInput)
        root.addView(descriptionInput)
        root.addView(latitudeInput)
        root.addView(longitudeInput)
        root.addView(openingHoursInput)
        root.addView(saveButton)
        root.addView(cancelButton)

        setContentView(root)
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

            Toast.makeText(
                this,
                "Toilet updated",
                Toast.LENGTH_SHORT
            ).show()
        }

        finish()
    }
}