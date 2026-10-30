package pgu.monin.moninlabpma4.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE login = :login AND password = :password")
    suspend fun login(login: String, password: String): User?

    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUsersCount(): Int

    @Query("UPDATE users SET isAdmin = 1 WHERE id = :userId")
    suspend fun makeAdmin(userId: Int)

    @Query("UPDATE users SET description = :description WHERE id = :userId")
    suspend fun descriptionChange(description: String, userId: Int)
}