package com.example.contestgame

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val location = intent.parcelable<LocationItem>(MainActivity.EXTRA_LOCATION)
            ?: run {
                finish()
                return
            }

        bindLocation(location)
        setupSpinner(location)
        setupRadioGroup(location)
        setupCheckbox(location)

        findViewById<Button>(R.id.buttonBack).setOnClickListener {
            finish()
        }
    }

    private fun bindLocation(location: LocationItem) {
        findViewById<ImageView>(R.id.imageDetail).setImageResource(location.imageResId)
        findViewById<TextView>(R.id.textDetailName).text = location.name
        findViewById<TextView>(R.id.textDetailPlace).text = location.place
        findViewById<TextView>(R.id.textLastVisitedValue).text = location.lastVisited
        findViewById<TextView>(R.id.textDescriptionValue).text = location.description

        findViewById<RatingBar>(R.id.ratingBarDetail).apply {
            rating = location.rating
            setIsIndicator(true)
        }

        findViewById<TextView>(R.id.textRatingValue).text =
            getString(R.string.rating_value, location.rating)
    }

    private fun setupSpinner(location: LocationItem) {
        val spinner = findViewById<Spinner>(R.id.spinnerBestSeason)
        ArrayAdapter.createFromResource(
            this,
            R.array.best_seasons,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter
        }
        spinner.setSelection(location.bestSeasonIndex)
    }

    private fun setupRadioGroup(location: LocationItem) {
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupTravelStyle)
        when (location.travelStyleIndex) {
            0 -> radioGroup.check(R.id.radioSolo)
            1 -> radioGroup.check(R.id.radioFriends)
            2 -> radioGroup.check(R.id.radioFamily)
        }
    }

    private fun setupCheckbox(location: LocationItem) {
        findViewById<CheckBox>(R.id.checkboxFamilyFriendly).isChecked = location.familyFriendly
    }

    private inline fun <reified T> Intent.parcelable(key: String): T? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            getParcelableExtra(key, T::class.java)
        } else {
            @Suppress("DEPRECATION")
            getParcelableExtra(key) as? T
        }
    }
}