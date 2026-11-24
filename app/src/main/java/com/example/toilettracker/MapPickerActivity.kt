package com.example.toilettracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker
import android.app.Activity
import android.content.Intent
import android.widget.Button

class MapPickerActivity : AppCompatActivity() {
    // Reference to the OSM map component.
    private lateinit var map: MapView

    // Stores the currently selected geographic location.
    private var selectedPoint: GeoPoint? = null

    // Displays the selected location on the map.
    private var marker: Marker? = null

    // Updates the selected location and its map marker.
    private fun setSelectedPoint(point: GeoPoint) {
        selectedPoint = point

        if (marker == null) {
            marker = Marker(map).apply {
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }

            map.overlays.add(marker)
        }

        marker?.position = point
        marker?.title = "Selected location"

        map.invalidate()
    }

    // Displays all saved toilets as markers on the map.
    private fun showExistingMarkers() {
        val toilets = AppData.toilets.findAll()

        toilets.forEach { toilet ->
            val point = GeoPoint(toilet.latitude, toilet.longitude)

            val toiletMarker = Marker(map).apply {
                position = point
                title = toilet.name
                snippet = toilet.description
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }

            map.overlays.add(toiletMarker)
        }

        map.invalidate()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Identify the application when requesting OSM map tiles.
        Configuration.getInstance().userAgentValue =
            "ToiletTracker/1.0 (Android; student project)"

        setContentView(R.layout.activity_map_picker)

        // Find and configure the map view.
        map = findViewById(R.id.map)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)

        // Check whether AddEditActivity provided coordinates.
        val hasCoordinates =
            intent.hasExtra("latitude") && intent.hasExtra("longitude")

        // Read coordinates passed from AddEditActivity.
        val lat = intent.getDoubleExtra("latitude", 52.259199)
        val lon = intent.getDoubleExtra("longitude", -7.102390)

        val start = GeoPoint(lat, lon)
        map.controller.setZoom(15.0)
        map.controller.setCenter(start)

        // Only select the initial location when coordinates were provided.
        if (hasCoordinates) {
            setSelectedPoint(start)
        }

        // Display previously saved toilet locations.
        showExistingMarkers()

        // Handle taps and long presses on the map.
        val receiver = object : MapEventsReceiver {

            override fun singleTapConfirmedHelper(point: GeoPoint): Boolean {
                setSelectedPoint(point)
                return true
            }

            override fun longPressHelper(point: GeoPoint): Boolean {
                setSelectedPoint(point)
                return true
            }
        }

        map.overlays.add(0,MapEventsOverlay(receiver))

        // Return the selected coordinates to AddEditActivity.
        findViewById<Button>(R.id.confirmLocationButton).setOnClickListener {

            val point = selectedPoint ?: return@setOnClickListener

            val resultIntent = Intent().apply {
                putExtra("latitude", point.latitude)
                putExtra("longitude", point.longitude)
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
    }

    override fun onPause() {
        map.onPause()
        super.onPause()
    }
}