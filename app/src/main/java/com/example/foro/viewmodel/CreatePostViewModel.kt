package com.example.foro.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.foro.database.AppDatabase
import com.example.foro.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CreatePostViewModel(application: Application) : AndroidViewModel(application) {

    private val postDao = AppDatabase.getInstance(application).postDao()

    fun createPost(title: String, topic: String, content: String, image: ByteArray?, authorId: Int) {
        val post = Post(
            title = title,
            topic = topic,
            content = content,
            image = image,
            authorId = authorId
        )

        viewModelScope.launch(Dispatchers.IO) {
            postDao.insertPost(post)
        }
    }
}