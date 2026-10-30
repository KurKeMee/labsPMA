package pgu.monin.moninlabpma4.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pgu.monin.moninlabpma4.data.AppDatabase
import pgu.monin.moninlabpma4.data.AuthLogger
import pgu.monin.moninlabpma4.data.User

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.Companion.getDatabase(application).userDao()

    val allUsers = dao.getAllUsers().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Companion.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    var currentUser by mutableStateOf<User?>(null)

    fun login(login: String, pass: String, onSuccess: () -> Unit, onError: () -> Unit) {
        viewModelScope.launch {
            val user = dao.login(login, pass)
            if (user != null) {
                currentUser = user
                AuthLogger.log(getApplication(),
                    "Успешный вход: ${user.login} (Админ: ${user.isAdmin})")
                onSuccess()
            } else {
                onError()
            }
        }
    }

    fun register(user: User, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val isFirst = dao.getUsersCount() == 0
            dao.insertUser(user.copy(isAdmin = isFirst))
            onSuccess()
        }
    }

    fun makeAdmin(userId: Int) {
        viewModelScope.launch {
            dao.makeAdmin(userId)
            if (currentUser?.id == userId) {
                currentUser = currentUser?.copy(isAdmin = true)
            }
        }
    }

    fun changeDescription(description: String, userId: Int){
        viewModelScope.launch {
            dao.descriptionChange(description, userId)
            currentUser = currentUser?.copy(description = description)
        }
    }

    fun logout() {
        currentUser?.let { user ->
            AuthLogger.log(getApplication(), "Выход из системы: ${user.login}")
        }
        currentUser = null
    }
}