// Displays saved toilets on Google Maps and lets users select or locate coordinates.
package com.example.toilettracker

import android.Manifest
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.location.Priority
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.tasks.CancellationTokenSource
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.content.Context
import android.location.LocationManager
import android.widget.Button
import android.widget.Toast

class GoogleMapPickerActivity : AppCompatActivity(), OnMapReadyCallback {
    // Reference to the Google Map after initialization.
    private lateinit var googleMap: GoogleMap

    // Stores the location chosen by tapping the map and its movable marker.
    private var selectedLocation: LatLng? = null
    private var selectedMarker: Marker? = null

    // Provides device location updates through Google Play services.
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    // Allows pending location requests to be cancelled when replaced or on exit.
    private var locationCancellationTokenSource: CancellationTokenSource? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_google_map_picker)

        // Find the map fragment from the XML layout.
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.googleMapContainer) as SupportMapFragment

        // Request notification when the map is ready.
        mapFragment.getMapAsync(this)

        // Initialize the location provider.
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        // Move the map to the user's location when requested.
        findViewById<Button>(R.id.myLocationButton).setOnClickListener {
            checkLocationPermission()
        }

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

        // Read coordinates passed by AddEditActivity when editing a toilet.
        val latitude = intent.getDoubleExtra("latitude", 52.245954)
        val longitude = intent.getDoubleExtra("longitude", -7.139539)

        // Accept the coordinates only when both values are present and in range.
        val hasCoordinates =
            intent.hasExtra("latitude") &&
                    intent.hasExtra("longitude") &&
                    latitude in -90.0..90.0 &&
                    longitude in -180.0..180.0

        // Center on existing coordinates, or Waterford when none were supplied.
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

    // Updates the chosen coordinates and creates or moves the selection marker.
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

    // Displays saved toilets as blue markers, distinct from the selection marker.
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

    // Continues location lookup if either precise or approximate access is granted.
    private val locationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val fineGranted =
                permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true

            val coarseGranted =
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

            if (fineGranted || coarseGranted) {
                checkLocationPermission()
            } else {
                Toast.makeText(
                    this,
                    "Location permission denied",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    // Checks device location settings and requests missing runtime permissions.
    private fun checkLocationPermission() {
        // Check whether location services are enabled.
        if (!isLocationEnabled()) {
            Toast.makeText(
                this,
                "Please enable Location Services in your phone settings",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val fineGranted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineGranted || coarseGranted) {
            moveToCurrentLocation()
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    // Requests a current device location and moves the camera without selecting it.
    private fun moveToCurrentLocation() {
        val fineGranted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        // Avoid a location request if permission was revoked.
        if (!fineGranted && !coarseGranted) return

        // Cancel any previous location request before starting a new one.
        locationCancellationTokenSource?.cancel()

        val cancellationTokenSource = CancellationTokenSource()
        locationCancellationTokenSource = cancellationTokenSource

        fusedLocationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            cancellationTokenSource.token
        ).addOnSuccessListener { location ->
            if (location != null) {
                val currentLocation = LatLng(
                    location.latitude,
                    location.longitude
                )
                googleMap.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(
                        currentLocation,
                        17f
                    )
                )
            } else {
                // The request completed, but no usable location was returned.
                val message = if (!isLocationEnabled()) {
                    "Please enable Location Services in your phone settings."
                } else {
                    "Current location unavailable. Please check your location settings and try again."
                }
                Toast.makeText(
                    this,
                    message,
                    Toast.LENGTH_LONG
                ).show()
            }
        }.addOnFailureListener {
            // The location task failed; show an error based on current settings.
            val message = if (!isLocationEnabled()) {
                "Please enable Location Services in your phone settings"
            } else {
                "Unable to get your location. Please try again."
            }
            Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // Checks whether GPS or network-based location services are enabled.
    private fun isLocationEnabled(): Boolean {
        val locationManager = getSystemService(
            Context.LOCATION_SERVICE
        ) as LocationManager

        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
    }

    // Cancels pending location requests when the Activity is destroyed.
    override fun onDestroy() {
        locationCancellationTokenSource?.cancel()
        locationCancellationTokenSource = null
        super.onDestroy()
    }
}