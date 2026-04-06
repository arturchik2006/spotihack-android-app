package com.example.spotihack.Data

import android.os.Parcelable
import androidx.versionedparcelable.ParcelField
import androidx.versionedparcelable.VersionedParcelize
import kotlinx.parcelize.Parcelize

@Parcelize
data class TTrack(
    val id: String,
    val name: String,
    val duration: Int,
    val videoId: String,
//    val status: ETrackStatus,
    val createdAt: String,
): Parcelable

//enum class ETrackStatus (
//    val UPLOADING :String = "uploading",
//    val PENDING:String = "pending",
//    val PROCESSING:String = "processing",
//    val READY:String = "ready",
//    val DOWNLOADING:String = "downloading",
//    val ERROR:String = "error",
//    )

@Parcelize
data class PlayList(
    val id: String,
    val name: String?,
    val favourite: Boolean,
    val tracks: List<TTrack>?,
    val durationSum: Int?,
    val trackCount: Int?,
): Parcelable

@Parcelize
data class Track(
    val album: String,
    val author: String,
    val createdAt: String,
    val duration: Int,
    val id: String,
    val name: String,
    val playlistTrackId: String,
    val status: String,
    val trackCreatedAt: String,
    val videoId: String,
): Parcelable


@Parcelize
data class MorePlayList(
    val createdAt: String? = null,
    val durationSum: Int? = 0,
    val favourite: Boolean? = false,
    val id: String? = null,
    val name: String? = null,
    val trackCount: Int? = 0,
    val tracks: List<Track> = emptyList(),
    val type: String? = null,
): Parcelable