package com.example.toilettracker.views.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.toilettracker.views.addedit.AddEditView
import com.example.toilettracker.R
import com.example.toilettracker.views.toiletlist.ToiletListView
import timber.log.Timber

class MainView : AppCompatActivity(){
    private lateinit var presenter: MainPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install the splash screen before initializing the activity.
        installSplashScreen()

        super.onCreate(savedInstanceState)

        if (Timber.treeCount == 0){
            Timber.plant(Timber.DebugTree())
        }

        Timber.d("MainActivity created")

        // Initialize the presenter and application data.
        presenter = MainPresenter(this)
        presenter.doInitialize()

        setContentView(R.layout.activity_main)

        val viewToiletsButton = findViewById<Button>(R.id.viewToiletsButton)

        val addToiletButton = findViewById<Button>(R.id.addToiletButton)

        viewToiletsButton.setOnClickListener {
            presenter.doViewToilets()
        }

        addToiletButton.setOnClickListener {
            presenter.doAddToilet()
        }
    }

    // Open the toilet list screen.
    fun navigateToToiletList() {
        startActivity(Intent(this, ToiletListView::class.java))
    }

    // Open the add toilet screen.
    fun navigateToAddToilet() {
        startActivity(Intent(this, AddEditView::class.java))
    }
}