package com.example.toilettracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber

class MainActivity : AppCompatActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Timber.treeCount == 0){
            Timber.plant(Timber.DebugTree())
        }

        Timber.d("MainActivity created")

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