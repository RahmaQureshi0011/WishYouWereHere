package com.example.contestgame

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerLocations = findViewById<RecyclerView>(R.id.recyclerLocations)
        val locations = LocationRepository.getLocations(this)

        recyclerLocations.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = LocationAdapter(locations) { selectedLocation ->
                openDetails(selectedLocation)
            }
            setHasFixedSize(true)
        }
    }

    private fun openDetails(location: LocationItem) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(EXTRA_LOCATION, location)
        }
        startActivity(intent)
    }

    companion object {
        const val EXTRA_LOCATION = "extra_location"
    }
}