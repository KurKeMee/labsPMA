package pgu.monin.labs

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class LabsApp : Application() {
    override fun onCreate() {
        super.onCreate()
        val mode = getSharedPreferences("settings", MODE_PRIVATE)
            .getInt("night_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        AppCompatDelegate.setDefaultNightMode(mode)
    }
}