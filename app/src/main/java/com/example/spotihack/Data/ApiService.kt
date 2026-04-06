package com.example.spotihack.Data

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Path

val retrofit = Retrofit
    .Builder()
    .baseUrl("https://spotihack.ru/api/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val playListService = retrofit.create(ApiService::class.java)


interface ApiService {
    @Headers("Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjM0NzAzNzhhLTY0NmMtNGI3Yy1iNzVhLTVlMmYwMTJmN2E2ZCIsImVtYWlsIjoiY2dlZGZncnRocmRmQGdtYWlsLmNvbSIsImlhdCI6MTc3NTQ2NDAwNCwiZXhwIjoxNzc2MDY4ODA0fQ.cblwuMum46Diq8bqri7WUnlQsIyTEYJKX3h0Vjcfw4w")
    @GET("playlists")
    suspend fun getPlayLists(): List<PlayList>

    @Headers("Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjM0NzAzNzhhLTY0NmMtNGI3Yy1iNzVhLTVlMmYwMTJmN2E2ZCIsImVtYWlsIjoiY2dlZGZncnRocmRmQGdtYWlsLmNvbSIsImlhdCI6MTc3NTQ2NDAwNCwiZXhwIjoxNzc2MDY4ODA0fQ.cblwuMum46Diq8bqri7WUnlQsIyTEYJKX3h0Vjcfw4w")
    @GET("playlist/{id}")
  suspend fun getPlayListById(@Path("id") playListId: String): MorePlayList

    @Headers("Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjM0NzAzNzhhLTY0NmMtNGI3Yy1iNzVhLTVlMmYwMTJmN2E2ZCIsImVtYWlsIjoiY2dlZGZncnRocmRmQGdtYWlsLmNvbSIsImlhdCI6MTc3NTQ2NDAwNCwiZXhwIjoxNzc2MDY4ODA0fQ.cblwuMum46Diq8bqri7WUnlQsIyTEYJKX3h0Vjcfw4w")
  @POST("track/upload")
  suspend fun addNewTrackInPlayList(
      @Body request: AddTrackRequest
  )
    @Headers("Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjM0NzAzNzhhLTY0NmMtNGI3Yy1iNzVhLTVlMmYwMTJmN2E2ZCIsImVtYWlsIjoiY2dlZGZncnRocmRmQGdtYWlsLmNvbSIsImlhdCI6MTc3NTQ2NDAwNCwiZXhwIjoxNzc2MDY4ODA0fQ.cblwuMum46Diq8bqri7WUnlQsIyTEYJKX3h0Vjcfw4w")
    @POST("playlist/create")
    suspend fun createNewPlayList(
        @Body request: CreateNewPlayList
    )


}