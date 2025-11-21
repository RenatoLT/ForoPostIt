package com.example.foro.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "post_votes")
data class PostVote(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val postId: Int,
    val userId: Int,
    val voteType: Int
)