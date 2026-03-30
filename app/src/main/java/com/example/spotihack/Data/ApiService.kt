package com.example.spotihack.Data

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path

val retrofit = Retrofit
    .Builder()
    .baseUrl("https://spotihack.ru/api/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val playListService = retrofit.create(ApiService::class.java)


interface ApiService {

    @GET("playlists")
    suspend fun getPlayLists(): List<PlayList>


    @GET("playlist/{id}")
  suspend fun getPlayListById(@Path("id") playListId: String): MorePlayList
}