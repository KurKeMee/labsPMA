package pgu.monin.moninlabpma4.ui

import android.app.Application
import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import pgu.monin.moninlabpma4.data.AppDatabase
import pgu.monin.moninlabpma4.data.AuthLogger
import pgu.monin.moninlabpma4.data.User
import kotlin.concurrent.thread

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).userDao()

    val allUsers = dao.getAllUsers().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    var currentUser by mutableStateOf<User?>(null)
    var isLoading by mutableStateOf(false)
        private set

    private val uiHandler = Handler(Looper.getMainLooper())

    fun login(login: String, pass: String, onSuccess: () -> Unit, onError: () -> Unit) {
        isLoading = true

        thread {
            try {
                Thread.sleep(3000)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }

            val user = runBlocking { dao.login(login, pass) }

            uiHandler.post {
                isLoading = false
                if (user != null) {
                    currentUser = user
                    AuthLogger.log(getApplication(), "Успешный вход: ${user.login}")
                    onSuccess()
                } else {
                    onError()
                }
            }
        }
    }

    fun register(user: User, onSuccess: () -> Unit) {
        isLoading = true

        thread {
            try {
                Thread.sleep(2000)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }

            val isFirst = runBlocking { dao.getUsersCount() == 0 }
            runBlocking { dao.insertUser(user.copy(isAdmin = isFirst)) }

            uiHandler.post {
                isLoading = false
                AuthLogger.log(
                    getApplication(), "Зарегистрирован новый пользователь: ${user.login}"
                )
                onSuccess()
            }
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

    fun logout() {
        currentUser?.let { user ->
            AuthLogger.log(getApplication(), "Выход из системы: ${user.login}")
        }
        currentUser = null
    }
}