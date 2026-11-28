// Displays the toilet form and delegates user actions to the presenter.
package com.example.toilettracker.views.addedit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.NumberPicker
import android.net.Uri
import android.content.Intent
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import com.example.toilettracker.views.map.GoogleMapPickerActivity
import com.example.toilettracker.R
import com.example.toilettracker.models.ToiletModel

class AddEditView : AppCompatActivity() {
    private lateinit var presenter: AddEditPresenter
    private lateinit var nameInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var latitudeInput: EditText
    private lateinit var longitudeInput: EditText
    private lateinit var openingTimePicker: NumberPicker
    private lateinit var closingTimePicker: NumberPicker

    // Displays the selected toilet image.
    private lateinit var imagePreview: ImageView

    // Generate time options in 30-minute intervals.
    private val timeOptions = (0 until 48).map { index ->
        val hour = index / 2
        val minute = if (index % 2 == 0) "00" else "30"

        "%02d:%s".format(hour, minute)
    }.toTypedArray()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        presenter = AddEditPresenter(this)

        setContentView(R.layout.activity_add_edit)

        // Connect UI components to the layout.
        nameInput = findViewById(R.id.nameInput)
        descriptionInput = findViewById(R.id.descriptionInput)
        latitudeInput = findViewById(R.id.latitudeInput)
        longitudeInput = findViewById(R.id.longitudeInput)
        openingTimePicker = findViewById(R.id.openingTimePicker)
        closingTimePicker = findViewById(R.id.closingTimePicker)
        // Connect the image preview to the layout.
        imagePreview = findViewById(R.id.imageViewAdd)

        // Delegate location selection to the presenter.
        findViewById<Button>(R.id.buttonLoc).setOnClickListener {
            presenter.doSelectLocation(
                latitudeInput.text.toString(),
                longitudeInput.text.toString()
            )
        }

        // Delegate image selection to the presenter.
        findViewById<Button>(R.id.imagePickButton).setOnClickListener {
            presenter.doSelectImage()
        }

        setupTimePicker(openingTimePicker)
        setupTimePicker(closingTimePicker)

        // Default opening hours: 09:00 - 18:00
        openingTimePicker.value = 18
        closingTimePicker.value = 36

        val saveButton = findViewById<Button>(R.id.saveButton)
        val cancelButton = findViewById<Button>(R.id.cancelButton)
        // Forward form input to the presenter.
        saveButton.setOnClickListener {
            presenter.doSaveToilet(
                nameText = nameInput.text.toString(),
                descriptionText = descriptionInput.text.toString(),
                latitudeText = latitudeInput.text.toString(),
                longitudeText = longitudeInput.text.toString(),
                openingTime = timeOptions[openingTimePicker.value],
                closingTime = timeOptions[closingTimePicker.value]
            )
        }
        cancelButton.setOnClickListener {
            presenter.doCancel()
        }

        // Initialize the form after all UI components are ready.
        presenter.doInitialize(
            intent.getLongExtra("id", -1L)
        )
    }

    // Receive the selected image and retain read permission.
    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()
        ) { uri: Uri? ->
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
                presenter.doImageSelected(uri)
            }
        }

    // Receive the selected coordinates from the map picker.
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

                    presenter.doLocationSelected(
                        latitude,
                        longitude
                    )
                }
            }
        }

    // Display an existing toilet in the form.
    fun showToilet(toilet: ToiletModel) {
        nameInput.setText(toilet.name)
        descriptionInput.setText(toilet.description)

        showLocation(
            toilet.latitude,
            toilet.longitude
        )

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

    // Display the selected image or the default icon.
    fun showImage(uri: Uri?) {
        if (uri != null) {
            imagePreview.setImageURI(uri)
        } else {
            imagePreview.setImageResource(
                android.R.drawable.ic_menu_gallery
            )
        }
    }

    // Display coordinates in the input fields.
    fun showLocation(latitude: Double, longitude: Double) {
        latitudeInput.setText(latitude.toString())
        longitudeInput.setText(longitude.toString())
    }

    // Launch the system image picker.
    fun openImagePicker() {
        imagePicker.launch(arrayOf("image/*"))
    }

    // Launch the map picker with optional existing coordinates.
    fun openMapPicker(
        latitude: Double?,
        longitude: Double?
    ) {
        val intent = Intent(
            this,
            GoogleMapPickerActivity::class.java
        )

        if (latitude != null && longitude != null) {
            intent.putExtra("latitude", latitude)
            intent.putExtra("longitude", longitude)
        }

        mapPicker.launch(intent)
    }

    // Display form validation errors.
    fun showNameError(message: String) {
        nameInput.error = message
    }

    fun showLatitudeError(message: String) {
        latitudeInput.error = message
    }

    fun showLongitudeError(message: String) {
        longitudeInput.error = message
    }

    // Display feedback provided by the presenter.
    fun showMessage(
        message: String,
        longDuration: Boolean = false
    ) {
        val duration = if (longDuration) {
            Toast.LENGTH_LONG
        } else {
            Toast.LENGTH_SHORT
        }

        Toast.makeText(this, message, duration).show()
    }

    // Close the current screen.
    fun navigateBack() {
        finish()
    }

    // Configure the NumberPicker with available time options.
    private fun setupTimePicker(picker: NumberPicker) {
        picker.minValue = 0
        picker.maxValue = timeOptions.size - 1
        picker.displayedValues = timeOptions
        picker.wrapSelectorWheel = true
    }
}