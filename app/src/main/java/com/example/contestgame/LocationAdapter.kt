package com.example.contestgame

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LocationAdapter(
    private val locations: List<LocationItem>,
    private val onItemClick: (LocationItem) -> Unit
) : RecyclerView.Adapter<LocationAdapter.LocationViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_location, parent, false)
        return LocationViewHolder(view)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        holder.bind(locations[position], onItemClick)
    }

    override fun getItemCount(): Int = locations.size

    class LocationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val locationImage: ImageView = itemView.findViewById(R.id.imageLocation)
        private val locationName: TextView = itemView.findViewById(R.id.textLocationName)
        private val locationPlace: TextView = itemView.findViewById(R.id.textLocationPlace)
        private val ratingBar: RatingBar = itemView.findViewById(R.id.ratingBarLocation)
        private val ratingValue: TextView = itemView.findViewById(R.id.textRatingValue)

        fun bind(location: LocationItem, onItemClick: (LocationItem) -> Unit) {
            locationImage.setImageResource(location.imageResId)
            locationImage.contentDescription = location.name
            locationName.text = location.name
            locationPlace.text = location.place
            ratingBar.rating = location.rating
            ratingValue.text = itemView.context.getString(R.string.rating_value, location.rating)

            itemView.setOnClickListener {
                onItemClick(location)
            }
        }
    }
}