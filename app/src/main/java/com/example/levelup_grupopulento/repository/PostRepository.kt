package com.example.levelup_grupopulento.repository

import com.example.levelup_grupopulento.data.model.Post
import com.example.levelup_grupopulento.data.remote.RetrofitInstance

class PostRepository {

    suspend fun getPosts(): List<Post>{
        return RetrofitInstance.api.getPosts()
    }
}