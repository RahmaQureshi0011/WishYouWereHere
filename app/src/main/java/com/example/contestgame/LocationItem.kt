package com.example.contestgame

import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

@Parcelize
data class LocationItem(
    val name: String,
    val place: String,
    val lastVisited: String,
    val rating: Float,
    @DrawableRes val imageResId: Int,
    val description: String,
    val bestSeasonIndex: Int,
    val travelStyleIndex: Int,
    val familyFriendly: Boolean
) : Parcelable