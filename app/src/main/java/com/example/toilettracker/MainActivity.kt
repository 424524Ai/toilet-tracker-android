package com.example.toilettracker

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(){
    private lateinit var listLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createUserInterface()
    }

    override fun onResume() {
        super.onResume()

        if (::listLayout.isInitialized) {
            displayToilets()
        }
    }

    private fun createUserInterface() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 320, 32, 32)
        }

        val title = TextView(this).apply {
            text = "Toilets"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val addButton = Button(this).apply {
            text = "Add Toilet"
            setOnClickListener {
                val intent = Intent(this@MainActivity, AddEditActivity::class.java)
                startActivity(intent)
            }
        }

        listLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        root.addView(
            title,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        root.addView(
            addButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        root.addView(
            listLayout,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        setContentView(root)

        displayToilets()
    }

    private fun displayToilets() {

        listLayout.removeAllViews()

        val toilets = AppData.toilets.findAll()

        if (toilets.isEmpty()) {

            val emptyText = TextView(this).apply {
                text = "No toilets added yet."
                textSize = 18f
                setPadding(0, 40, 0, 40)
            }

            listLayout.addView(emptyText)

            return
        }

        for (toilet in toilets) {

            val toiletLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(0, 20, 0, 20)
            }

            val name = TextView(this).apply {
//                text = "${toilet.id}: ${toilet.name}"
                text = toilet.name
                textSize = 20f
            }

            val toiletDescription = TextView(this).apply {
                text = toilet.description
                textSize = 16f
            }

            val coordinates = TextView(this).apply {
                text = "Latitude: ${toilet.latitude}, Longitude: ${toilet.longitude}"
                textSize = 14f
            }

            val openingHours = TextView(this).apply {
                text = "Opening Hours: ${toilet.openingHours}"
                textSize = 14f
            }
            val editButton = Button(this).apply {
                text = "Edit"

                setOnClickListener {
                    val intent = Intent(
                        this@MainActivity,
                        AddEditActivity::class.java
                    )

                    intent.putExtra("id", toilet.id)

                    startActivity(intent)
                }
            }

            val deleteButton = Button(this).apply {
                text = "Delete"

                setOnClickListener {
                    AppData.toilets.delete(toilet.id)
                    displayToilets()
                }
            }

            toiletLayout.addView(name)
            toiletLayout.addView(toiletDescription)
            toiletLayout.addView(coordinates)
            toiletLayout.addView(openingHours)
            toiletLayout.addView(editButton)
            toiletLayout.addView(deleteButton)

            listLayout.addView(toiletLayout)
        }
    }

}