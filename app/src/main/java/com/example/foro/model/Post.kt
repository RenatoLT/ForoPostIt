package com.example.foro.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
class Post (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val image: ByteArray? = null,
    val content: String,
    val authorId: Int,
    val topic: String,
    val time: Long = System.currentTimeMillis(),
)
