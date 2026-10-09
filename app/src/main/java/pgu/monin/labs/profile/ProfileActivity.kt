package pgu.monin.labs.profile

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import pgu.monin.labs.R

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        Log.i(TAG, "onCreate")

        val login = intent.getStringExtra("login") ?: ""
        val fio = intent.getStringExtra("fio") ?: ""
        val birth = intent.getStringExtra("birth") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""

        findViewById<TextView>(R.id.textLogin).text = "${getString(R.string.label_login)}: $login"
        findViewById<TextView>(R.id.textFio).text = "${getString(R.string.label_fio)}: $fio"
        findViewById<TextView>(R.id.textBirthDate).text =
            "${getString(R.string.label_birthdate)}: $birth"
        findViewById<TextView>(R.id.textGender).text =
            "${getString(R.string.label_gender)}: $gender"
    }

    companion object {
        private const val TAG = "ProfileActivity"
    }
}