package com.example.foro.repository

import com.example.foro.dao.UserDao
import com.example.foro.model.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {

    fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers()

    suspend fun getUserByUsername(username: String): User? = userDao.getUserByUsername(username)

    suspend fun getUserById(userId: Int): User? = userDao.getUserById(userId)

    suspend fun insertUser(user: User) = userDao.insertUser(user)

    suspend fun registerUser(username: String, email: String, password: String, isA: Boolean): Result<Unit> {
        val existingUser = userDao.getUserByEmail(email)
        return if (existingUser != null) {
            Result.failure(Exception("El correo ya está registrado"))
        } else {
            val newUser = User(username = username, email = email, password = password, isA = isA)
            userDao.insertUser(newUser)
            Result.success(Unit)
        }
    }

    suspend fun loginUser(email: String, password: String): Result<User> {
        val user = userDao.login(email, password)
        return if (user != null) {
            Result.success(user)
        } else {
            Result.failure(Exception("Correo o contraseña incorrectos"))
        }
    }
}