package com.tata.responsi

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class RestaurantModel(
    val name: String,
    val address: String,
    val image: String,
    val hours: Hours,
    val menus: MutableList<MenuModel>, // Diubah jadi MutableList
    val deliveryCharge: Double
) : Parcelable
