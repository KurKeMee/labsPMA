package pgu.monin.labs.menu

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import pgu.monin.labs.R
import pgu.monin.labs.UserListActivity
import pgu.monin.labs.settings.SettingsActivity
import androidx.core.net.toUri
import pgu.monin.labs.profile.ProfileActivity

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)
        Log.i(TAG, "onCreate")

        val login = intent.getStringExtra("login") ?: "не заполнено"
        val fio = intent.getStringExtra("fio") ?: "не заполнено"
        val birth = intent.getStringExtra("birth") ?: "не заполнено"
        val gender = intent.getStringExtra("gender") ?: "не заполнено"

        findViewById<Button>(R.id.buttonStart).setOnClickListener {
            Log.i(TAG, "start clicked")
            startActivity(Intent(this, UserListActivity::class.java))
        }

        findViewById<Button>(R.id.buttonProfile).setOnClickListener {
            Log.i(TAG, "profile clicked")
            val intent = Intent(this, ProfileActivity::class.java).apply {
                putExtra("login", login)
                putExtra("fio", fio)
                putExtra("birth", birth)
                putExtra("gender", gender)
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.buttonSettings).setOnClickListener {
            Log.i(TAG, "settings clicked")
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<Button>(R.id.buttonReport).setOnClickListener {
            Log.i(TAG, "report clicked")
            sendReport()
        }

        findViewById<Button>(R.id.buttonExit).setOnClickListener {
            Log.i(TAG, "exit clicked")
            finishAffinity()
        }
    }

    private fun sendReport() {
        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:support@example.com".toUri()
            putExtra(Intent.EXTRA_SUBJECT, "Проблема в приложении")
        }
        if (emailIntent.resolveActivity(packageManager) != null) {
            startActivity(emailIntent)
            return
        }
        val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+70000000000"))
        if (dialIntent.resolveActivity(packageManager) != null) {
            startActivity(dialIntent)
            return
        }
        Log.w(TAG, "Нет приложения для почты или звонков")
    }

    companion object {
        private const val TAG = "MenuActivity"
    }
}