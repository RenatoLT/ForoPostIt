package com.example.foro.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.foro.model.PostVote
import kotlinx.coroutines.flow.Flow

@Dao
interface PostVoteDao {

    @Query("SELECT COALESCE(SUM(voteType),0) FROM post_votes WHERE postId = :postId")
    fun getVoteCountForPost(postId: Int): Flow<Int>

    @Query("SELECT * FROM post_votes WHERE postId = :postId AND userId = :userId LIMIT 1")
    suspend fun getUserVoteForPost(postId: Int, userId: Int): PostVote?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertVote(vote: PostVote):Long
}