package com.example.spotihack.Data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class AddTrackRequest(
    val link: String,
    val playlistId: String
): Parcelable
