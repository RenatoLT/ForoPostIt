package com.example.foro.repository


import com.example.foro.dao.CommentDao
import com.example.foro.model.Comment
import kotlinx.coroutines.flow.Flow

class CommentRepository(private val commentDao: CommentDao) {
    fun getCommentsByArticle(articleId: Int): Flow<List<Comment>> =
        commentDao.getCommentsByArticle(articleId)

    suspend fun insertComment(comment: Comment) = commentDao.insertComment(comment)
}