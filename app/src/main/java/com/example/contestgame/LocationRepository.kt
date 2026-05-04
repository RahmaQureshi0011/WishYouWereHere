package com.example.contestgame

import android.content.Context

object LocationRepository {

    fun getLocations(context: Context): List<LocationItem> {
        return listOf(
            LocationItem(
                name = context.getString(R.string.location_1_name),
                place = context.getString(R.string.location_1_place),
                lastVisited = context.getString(R.string.location_1_last_visited),
                rating = 4.8f,
                imageResId = R.drawable.location_sydney_opera_house,
                description = context.getString(R.string.location_1_description),
                bestSeasonIndex = 0,
                travelStyleIndex = 2,
                familyFriendly = true
            ),
            LocationItem(
                name = context.getString(R.string.location_2_name),
                place = context.getString(R.string.location_2_place),
                lastVisited = context.getString(R.string.location_2_last_visited),
                rating = 4.6f,
                imageResId = R.drawable.location_bondi_beach,
                description = context.getString(R.string.location_2_description),
                bestSeasonIndex = 1,
                travelStyleIndex = 1,
                familyFriendly = true
            ),
            LocationItem(
                name = context.getString(R.string.location_3_name),
                place = context.getString(R.string.location_3_place),
                lastVisited = context.getString(R.string.location_3_last_visited),
                rating = 4.7f,
                imageResId = R.drawable.location_great_ocean_road,
                description = context.getString(R.string.location_3_description),
                bestSeasonIndex = 2,
                travelStyleIndex = 0,
                familyFriendly = true
            ),
            LocationItem(
                name = context.getString(R.string.location_4_name),
                place = context.getString(R.string.location_4_place),
                lastVisited = context.getString(R.string.location_4_last_visited),
                rating = 4.5f,
                imageResId = R.drawable.location_uluru,
                description = context.getString(R.string.location_4_description),
                bestSeasonIndex = 3,
                travelStyleIndex = 1,
                familyFriendly = false
            )
        )
    }
}