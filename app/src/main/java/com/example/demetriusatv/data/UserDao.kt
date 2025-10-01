package com.example.demetriusatv.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.demetriusatv.model.User

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    suspend fun getAll(): List<User>

    @Insert
    suspend fun insert(user: User)
}
