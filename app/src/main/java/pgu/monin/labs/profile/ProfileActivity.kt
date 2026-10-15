package pgu.monin.labs.profile

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import pgu.monin.labs.R
import pgu.monin.labs.WelcomeActivity
import pgu.monin.labs.menu.MenuActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        Log.i(TAG, "onCreate")

        val login = intent.getStringExtra("login") ?: "не заполнено"
        val fio = intent.getStringExtra("fio") ?: "не заполнено"
        val birth = intent.getStringExtra("birth") ?: "не заполнено"
        val gender = intent.getStringExtra("gender") ?: "не заполнено"

        findViewById<TextView>(R.id.textLogin).text = "${getString(R.string.label_login)}: $login"
        findViewById<TextView>(R.id.textFio).text = "${getString(R.string.label_fio)}: $fio"
        findViewById<TextView>(R.id.textBirthDate).text =
            "${getString(R.string.label_birthdate)}: $birth"
        findViewById<TextView>(R.id.textGender).text =
            "${getString(R.string.label_gender)}: $gender"

        findViewById<Button>(R.id.buttonReturnMenu).setOnClickListener {
            Log.i(TAG, "to menu clicked")
            val intent = Intent(this, MenuActivity::class.java).apply {
                putExtra("login", login)
                putExtra("fio", fio)
                putExtra("birth", birth)
                putExtra("gender", gender)
            }
            startActivity(intent)
        }
    }

    companion object {
        private const val TAG = "ProfileActivity"
    }
}