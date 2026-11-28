package com.example.toilettracker.views.toiletlist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AlertDialog
import timber.log.Timber
import androidx.appcompat.widget.SearchView
import com.example.toilettracker.AddEditActivity
import com.example.toilettracker.AppData
import com.example.toilettracker.R
import com.example.toilettracker.ToiletModel

class ToiletListView : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ToiletAdapter
    private lateinit var searchInput: SearchView
    private lateinit var presenter: ToiletListPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        presenter = ToiletListPresenter(this)
        setContentView(R.layout.activity_toilet_list)
        recyclerView = findViewById(R.id.toiletsRecyclerView)

        adapter = ToiletAdapter(
            toilets = emptyList(),
            listener = object : OnToiletListener {
                override fun onToiletClick(toilet: ToiletModel) {
                    presenter.doEditToilet(toilet)
                }

                override fun onToiletLongClick(toilet: ToiletModel): Boolean {
                    presenter.doRequestDelete(toilet)
                    return true
                }
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = adapter

        searchInput = findViewById(R.id.searchInput)

        searchInput.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                return true
            }
            override fun onQueryTextChange(newText: String): Boolean {
                presenter.doFilterToilets(newText)
                return true
            }
        })

        val returnButton = findViewById<Button>(R.id.returnButton)
        returnButton.setOnClickListener {
            presenter.doReturn()
        }
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized && ::searchInput.isInitialized) {
            presenter.doFilterToilets(searchInput.query.toString())
        }
    }

    // Open the selected toilet for editing.
    fun navigateToEditToilet(id: Long) {
        val intent = Intent(this, AddEditActivity::class.java)
        intent.putExtra("id", id)
        startActivity(intent)
    }

    // Display a confirmation dialog before deletion.
    fun showDeleteConfirmation(toilet: ToiletModel) {
        AlertDialog.Builder(this)
            .setTitle("Delete Toilet")
            .setMessage("Are you sure you want to delete ${toilet.name}?")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Delete") { _, _ ->
                presenter.doDeleteToilet(
                    toilet,
                    searchInput.query.toString()
                )
            }
            .show()
    }

    // Display toilet records provided by the presenter.
    fun showToilets(toilets: List<ToiletModel>) {
        adapter.updateToilets(toilets)
    }

    // Return to the previous screen.
    fun navigateBack() {
        finish()
    }
}
