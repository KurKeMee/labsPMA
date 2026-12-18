package pgu.monin.moninlabpma4.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val login: String,
    val password: String,
    val fio: String,
    val birth: String,
    val gender: String,
    val description: String,
    val avatarColor: Int,
    var isAdmin: Boolean = false,
    val avatarUri: String? = null,
)