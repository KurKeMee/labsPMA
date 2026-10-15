package pgu.monin.labs

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import pgu.monin.labs.menu.MenuActivity
import pgu.monin.labs.profile.ProfileActivity
import pgu.monin.labs.profile.RegisterActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var editLogin: EditText
    private lateinit var editPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_welcome)
        Log.i(TAG, "onCreate")

        editLogin = findViewById(R.id.editLogin)
        editPassword = findViewById(R.id.editPassword)

        savedInstanceState?.let {
            editLogin.setText(it.getString(KEY_LOGIN, ""))
            editPassword.setText(it.getString(KEY_PASSWORD, ""))
        }

        findViewById<Button>(R.id.buttonLogin).setOnClickListener {
            Log.i(TAG, "login clicked: ${editLogin.text}")
            val intent = Intent(this, ProfileActivity::class.java).apply {
                putExtra("login", editLogin.text.toString())
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.buttonRegister).setOnClickListener {
            Log.i(TAG, "register clicked")
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        findViewById<Button>(R.id.buttonExit).setOnClickListener {
            Log.i(TAG, "exit clicked")
            finishAffinity()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.i(TAG, "onSaveInstanceState")
        outState.putString(KEY_LOGIN, editLogin.text.toString())
        outState.putString(KEY_PASSWORD, editPassword.text.toString())
    }

    override fun onStart() {
        super.onStart();
        Log.i(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume();
        Log.i(TAG, "onResume")
    }

    override fun onPause() {
        Log.i(TAG, "onPause"); super.onPause()
    }

    override fun onStop() {
        Log.i(TAG, "onStop"); super.onStop()
    }

    override fun onRestart() {
        super.onRestart(); Log.i(TAG, "onRestart")
    }

    override fun onDestroy() {
        Log.i(TAG, "onDestroy"); super.onDestroy()
    }

    companion object {
        private const val TAG = "WelcomeActivity"
        private const val KEY_LOGIN = "login"
        private const val KEY_PASSWORD = "password"
    }
}