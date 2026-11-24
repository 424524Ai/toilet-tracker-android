package com.example.toilettracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber
import android.widget.NumberPicker
import android.net.Uri
import android.content.Intent
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts

class AddEditActivity : AppCompatActivity() {
    private lateinit var nameInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var latitudeInput: EditText
    private lateinit var longitudeInput: EditText
    private lateinit var openingTimePicker: NumberPicker
    private lateinit var closingTimePicker: NumberPicker
    private var editingId: Long? = null

    // Displays the selected toilet image.
    private lateinit var imagePreview: ImageView

    // Stores the URI of the selected image.
    private var selectedImageUri: Uri? = null
    private val timeOptions = (0 until 48).map { index ->
        val hour = index / 2
        val minute = if (index % 2 == 0) "00" else "30"

        "%02d:%s".format(hour, minute)
    }.toTypedArray()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Load UI from XML
        setContentView(R.layout.activity_add_edit)
        // Connect EditTexts to XML views
        nameInput = findViewById(R.id.nameInput)
        descriptionInput = findViewById(R.id.descriptionInput)
        latitudeInput = findViewById(R.id.latitudeInput)
        longitudeInput = findViewById(R.id.longitudeInput)
        openingTimePicker = findViewById(R.id.openingTimePicker)
        closingTimePicker = findViewById(R.id.closingTimePicker)

        // Connect the image preview to the layout.
        imagePreview = findViewById(R.id.imageViewAdd)

        // Open the map picker when the location button is clicked.
        findViewById<Button>(R.id.buttonLoc).setOnClickListener {
            val intent = Intent(this, GoogleMapPickerActivity::class.java)
            val latitude = latitudeInput.text.toString().trim().toDoubleOrNull()
            val longitude = longitudeInput.text.toString().trim().toDoubleOrNull()
            if (latitude != null && longitude != null &&
                latitude in -90.0..90.0 && longitude in -180.0..180.0
            ) {
                intent.putExtra("latitude", latitude)
                intent.putExtra("longitude", longitude)
            }
            mapPicker.launch(intent)
        }

        // Open the image picker when the button is clicked.
        findViewById<Button>(R.id.imagePickButton).setOnClickListener {
            imagePicker.launch(arrayOf("image/*"))
        }

        setupTimePicker(openingTimePicker)
        setupTimePicker(closingTimePicker)

        // Default opening hours: 09:00 - 18:00
        openingTimePicker.value = 18
        closingTimePicker.value = 36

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

    // Opens the system document picker and handles the selected image.
    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
            if (uri != null) {

                // Keep permission to read the selected image later.
                try {
                    contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                } catch (_: SecurityException) {
                    // Some providers do not support persistent URI permissions.
                }

                selectedImageUri = uri

                // Display the selected image in the form.
                imagePreview.setImageURI(uri)
            }
        }

    // Opens the map picker and receives the selected coordinates.
    private val mapPicker =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data ?: return@registerForActivityResult

                // Update the coordinate fields with the selected location.
                if (data.hasExtra("latitude") && data.hasExtra("longitude")) {
                    val latitude = data.getDoubleExtra("latitude", 0.0)
                    val longitude = data.getDoubleExtra("longitude", 0.0)

                    latitudeInput.setText(latitude.toString())
                    longitudeInput.setText(longitude.toString())
                }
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

        // Restore the saved image URI when editing a toilet.
        selectedImageUri = toilet.imageUri?.let { Uri.parse(it) }

        if (selectedImageUri != null) {
            imagePreview.setImageURI(selectedImageUri)
        } else {
            // Show the default icon when no image is saved.
            imagePreview.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        val times = toilet.openingHours.split(" - ")
        if (times.size == 2){
            val openingIndex = timeOptions.indexOf(times[0])
            val closingIndex = timeOptions.indexOf(times[1])

            if (openingIndex >= 0) {
                openingTimePicker.value = openingIndex
            }

            if (closingIndex >= 0) {
                closingTimePicker.value = closingIndex
            }
        }
    }
    private fun saveToilet() {

        val name = nameInput.text.toString().trim()
        val description = descriptionInput.text.toString().trim()

        if (name.isEmpty()) {
            nameInput.error = "Name is required"
            return
        }

        val openingTime = timeOptions[openingTimePicker.value]
        val closingTime = timeOptions[closingTimePicker.value]
        val openingHours = "$openingTime - $closingTime"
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
        try {
            if (editingId == null || editingId == -1L) {
                val toilet = ToiletModel(
                    name = name,
                    description = description,
                    latitude = latitude,
                    longitude = longitude,
                    openingHours = openingHours,
                    imageUri = selectedImageUri?.toString()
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
                    openingHours = openingHours,
                    imageUri = selectedImageUri?.toString()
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
        } catch (e: IllegalArgumentException) {
            // Display validation errors without crashing the app.
            Timber.w(e, "Toilet validation failed")

            Toast.makeText(
                this,
                e.message ?: "Please check the entered values.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
    private fun setupTimePicker(picker: NumberPicker) {
        picker.minValue = 0
        picker.maxValue = timeOptions.size - 1
        picker.displayedValues = timeOptions
        picker.wrapSelectorWheel = true
    }
}