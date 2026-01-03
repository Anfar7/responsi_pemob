package com.tata.responsi

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Hours(
    val Sunday: String,
    val Monday: String,
    val Tuesday: String,
    val Wednesday: String,
    val Thursday: String,
    val Friday: String,
    val Saturday: String
) : Parcelable
