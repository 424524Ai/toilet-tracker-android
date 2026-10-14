package com.example.toilettracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ToiletListActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ToiletAdapter

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_toilet_list)

        recyclerView = findViewById(R.id.toiletsRecyclerView)

        adapter = ToiletAdapter(
            toilets = AppData.toilets.findAll(),
            onEdit = {toilet -> editToilet(toilet)},
            onDelete = {toilet -> deleteToilet(toilet)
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

        if (::adapter.isInitialized){
            adapter.updateToilets(
                AppData.toilets.findAll()
            )
        }
    }

    private fun editToilet(toilet: ToiletModel){
        val intent = Intent(this, AddEditActivity::class.java)

        intent.putExtra("id", toilet.id)

        startActivity(intent)
    }

    private fun deleteToilet(toilet: ToiletModel){
        AppData.toilets.delete(toilet.id)

        adapter.updateToilets(
            AppData.toilets.findAll()
        )
    }
}