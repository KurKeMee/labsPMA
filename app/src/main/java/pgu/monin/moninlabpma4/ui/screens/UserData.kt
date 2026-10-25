package pgu.monin.moninlabpma4.ui.screens

data class UserData(
    val login: String = "",
    val fio: String = "",
    val birth: String = "",
    val gender: String = "",
    val avatarColor: Int = 0xFF90CAF9.toInt()
)

data class User(
    val name: String,
    val avatarColor: Int
)