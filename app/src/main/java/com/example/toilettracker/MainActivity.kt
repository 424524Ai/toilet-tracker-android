package com.example.toilettracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
class MainActivity : AppCompatActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install the splash screen before initializing the activity.
        installSplashScreen()
        
        super.onCreate(savedInstanceState)

        if (Timber.treeCount == 0){
            Timber.plant(Timber.DebugTree())
        }

        Timber.d("MainActivity created")

        // Initializes JSON storage and loads saved toilet records
        AppData.initialize(this)

        setContentView(R.layout.activity_main)

        val viewToiletsButton = findViewById<Button>(R.id.viewToiletsButton)

        val addToiletButton = findViewById<Button>(R.id.addToiletButton)

        viewToiletsButton.setOnClickListener {
            startActivity(Intent(this, ToiletListActivity::class.java))
        }

        addToiletButton.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }
    }
}