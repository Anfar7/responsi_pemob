package com.tata.responsi

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MenuModel(
    val name: String,
    val price: Int,
    val image: String,
    var quantity: Int = 0
) : Parcelable
