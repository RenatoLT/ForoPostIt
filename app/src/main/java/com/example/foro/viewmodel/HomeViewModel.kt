package com.example.foro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foro.dao.PostVoteDao
import com.example.foro.dao.UserDao
import com.example.foro.model.Comment
import com.example.foro.model.PostVote
import com.example.foro.repository.CommentRepository
import com.example.foro.repository.PostRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val postRepository: PostRepository,
    private val commentRepository: CommentRepository,
    private val postVoteDao: PostVoteDao,
    private val userDao: UserDao
) : ViewModel() {

    // Lista de posts
    val posts = postRepository.getAllPosts()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun getUsername(userId: Int) = userDao.getUsernameById(userId)
        .stateIn(viewModelScope, SharingStarted.Lazily, "Usuario")

    fun getPostFlowById(postId: Int) = posts
        .map { list -> list.find { it.id == postId } }

    fun getCommentsForPost(postId: Int) = commentRepository.getCommentsByArticle(postId)

    fun addComment(postId: Int, userId: Int, text: String) {
        viewModelScope.launch {
            commentRepository.insertComment(
                Comment(
                    postId = postId,
                    userId = userId,
                    text = text
                )
            )
        }
    }

    fun getVoteCount(postId: Int): StateFlow<Int> = postVoteDao.getVoteCountForPost(postId)
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    fun votePost(postId: Int, userId: Int, voteType: Int) {
        viewModelScope.launch {
            val existingVote = postVoteDao.getUserVoteForPost(postId, userId)
            if (existingVote == null) {
                postVoteDao.insertVote(PostVote(postId = postId, userId = userId, voteType = voteType))
            } else if (existingVote.voteType != voteType) {
                postVoteDao.insertVote(existingVote.copy(voteType = voteType))
            }
        }
    }
}