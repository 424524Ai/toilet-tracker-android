// Displays a Google Map for selecting toilet locations.
package com.example.toilettracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import android.app.Activity
import android.content.Intent
import android.widget.Button
import com.google.android.gms.maps.model.BitmapDescriptorFactory

class GoogleMapPickerActivity : AppCompatActivity(), OnMapReadyCallback {
    // Reference to the Google Map after initialization.
    private lateinit var googleMap: GoogleMap

    // Currently selected location and its marker.
    private var selectedLocation: LatLng? = null
    private var selectedMarker: Marker? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_google_map_picker)

        // Find the map fragment from the XML layout.
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.googleMapContainer) as SupportMapFragment

        // Request notification when the map is ready.
        mapFragment.getMapAsync(this)

        // Return the selected coordinates to AddEditActivity.
        findViewById<Button>(R.id.confirmLocationButton).setOnClickListener {

            // Do nothing if the user has not selected a location.
            val location = selectedLocation ?: return@setOnClickListener

            val resultIntent = Intent().apply {
                putExtra("latitude", location.latitude)
                putExtra("longitude", location.longitude)
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }

    // Called when the Google Map is ready to use.
    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        // Check whether valid coordinates were passed from AddEditActivity.
        val latitude = intent.getDoubleExtra("latitude", 52.245954)
        val longitude = intent.getDoubleExtra("longitude", -7.139539)

        val hasCoordinates =
            intent.hasExtra("latitude") &&
                    intent.hasExtra("longitude") &&
                    latitude in -90.0..90.0 &&
                    longitude in -180.0..180.0

        // Use existing coordinates or the default Waterford location.
        val startLocation = if (hasCoordinates) {
            LatLng(latitude, longitude)
        } else {
            LatLng(52.245954, -7.139539)
        }

        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(startLocation, 15f)
        )

        // Show the existing location marker when editing.
        if (hasCoordinates) {
            setSelectedLocation(startLocation)
        }

        // Display saved toilet markers.
        showExistingMarkers()

        // Update the selected location when the map is tapped.
        googleMap.setOnMapClickListener { location ->
            setSelectedLocation(location)
        }
    }

    // Creates or moves the marker to the selected location.
    private fun setSelectedLocation(location: LatLng) {
        selectedLocation = location

        if (selectedMarker == null) {
            selectedMarker = googleMap.addMarker(
                MarkerOptions()
                    .position(location)
                    .title("Selected Location")
            )
        } else {
            selectedMarker?.position = location
        }
    }

    // Displays all saved toilets as markers on Google Maps.
    private fun showExistingMarkers() {
        AppData.toilets.findAll().forEach { toilet ->

            val toiletLocation = LatLng(
                toilet.latitude,
                toilet.longitude
            )

            googleMap.addMarker(
                MarkerOptions()
                    .position(toiletLocation)
                    .title(toilet.name)
                    .snippet(toilet.description)
                    .icon(
                        BitmapDescriptorFactory.defaultMarker(
                            BitmapDescriptorFactory.HUE_AZURE
                        )
                    )
            )
        }
    }
}