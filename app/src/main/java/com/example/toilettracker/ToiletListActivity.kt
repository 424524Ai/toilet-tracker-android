package com.example.toilettracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AlertDialog
import timber.log.Timber

class ToiletListActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ToiletAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_toilet_list)

        recyclerView = findViewById(R.id.toiletsRecyclerView)

        adapter = ToiletAdapter(
            toilets = AppData.toilets.findAll(),
            listener = object : OnToiletListener {
                override fun onToiletClick(toilet: ToiletModel) {
                    editToilet(toilet)
                }

                override fun onToiletLongClick(toilet: ToiletModel): Boolean {
                    showDeleteConfirmation(toilet)
                    return true
                }
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = adapter

        val returnButton = findViewById<Button>(R.id.returnButton)

        returnButton.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()

        if (::adapter.isInitialized) {
            adapter.updateToilets(
                AppData.toilets.findAll()
            )
        }
    }

    private fun editToilet(toilet: ToiletModel) {
        Timber.d("Editing toilet id = ${toilet.id}")
        val intent = Intent(this, AddEditActivity::class.java)

        intent.putExtra("id", toilet.id)

        startActivity(intent)
    }

    private fun deleteToilet(toilet: ToiletModel) {
        AppData.toilets.delete(toilet.id)

        Timber.d("Deleted toilet id = ${toilet.id}")

        adapter.updateToilets(
            AppData.toilets.findAll()
        )
    }

    private fun showDeleteConfirmation(toilet: ToiletModel) {
        Timber.d("Delete confirmation requested for toilet id = ${toilet.id}")
        AlertDialog.Builder(this)
            .setTitle("Delete Toilet")
            .setMessage("Are you sure you want to delete ${toilet.name}?")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Delete") { _, _ ->
                deleteToilet(toilet)
            }
            .show()
    }
}
