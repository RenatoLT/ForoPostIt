package com.example.foro.repository

import com.example.foro.dao.PostDao
import com.example.foro.model.Post
import kotlinx.coroutines.flow.Flow

class PostRepository(
    private val postDao: PostDao,

) {
    fun getAllPosts(): Flow<List<Post>> = postDao.getAllPosts()

    fun getPostsByTopic(topic: String): Flow<List<Post>> =
        postDao.getPostsByTopic(topic)

    suspend fun getPostById(id: Int): Post? = postDao.getPostById(id)

    suspend fun insertPost(post: Post) = postDao.insertPost(post)

    suspend fun deletePost(post: Post) = postDao.deletePost(post)

    suspend fun updatePost(post: Post) = postDao.updatePost(post)

}