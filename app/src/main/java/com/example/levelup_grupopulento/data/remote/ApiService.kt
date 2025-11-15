package com.example.levelup_grupopulento.data.remote

import com.example.levelup_grupopulento.data.model.Post
import retrofit2.http.GET

interface ApiService {

    @GET("/posts")
    suspend fun getPosts(): List<Post>
}