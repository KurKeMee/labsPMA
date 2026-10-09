package pgu.monin.labs.profile

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RadioGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import pgu.monin.labs.R

class RegisterActivity : AppCompatActivity() {
    private lateinit var editLogin: EditText
    private lateinit var editPassword: EditText
    private lateinit var editFullName: EditText
    private lateinit var editBirth: EditText
    private lateinit var radioGender: RadioGroup
    private lateinit var imageAvatar: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        Log.i(TAG, "RegisterActivity onCreate")

        editLogin = findViewById(R.id.editLogin)
        editPassword = findViewById(R.id.editPassword)
        editFullName = findViewById(R.id.editFullName)
        editBirth = findViewById(R.id.editBirthDate)
        radioGender = findViewById(R.id.radioGender)
        imageAvatar = findViewById(R.id.imageAvatar)

        findViewById<Button>(R.id.buttonPickAvatar).setOnClickListener {
            Log.i(TAG, "buttonPickAvatar clicked")
            AlertDialog.Builder(this)
                .setTitle("Выбор аватара")
                .setItems(arrayOf("Аватар 1", "Аватар 2", "Аватар 3")) { _, which ->
                    Log.i(TAG, "avatar picked: $which")
                    imageAvatar.setBackgroundColor(
                        when (which) {
                            0 -> 0xFFEF9A9A.toInt()
                            1 -> 0xFFA5D6A7.toInt()
                            else -> 0xFF90CAF9.toInt()
                        }
                    )
                }
                .show()
        }

        imageAvatar.setOnClickListener {
            Log.i(TAG, "imageAvatar clicked")
        }

        findViewById<Button>(R.id.buttonRegister).setOnClickListener {
            val gender = when (radioGender.checkedRadioButtonId) {
                R.id.radioMale -> "М"
                R.id.radioFemale -> "Ж"
                else -> "не указан"
            }
            Log.i(
                TAG,
                "Register clicked: login=${editLogin.text}, " +
                        "password=${editPassword.text}, " +
                        "fio=${editFullName.text}, " +
                        "birth=${editBirth.text}, " +
                        "gender=$gender"
            )
            val intent = Intent(this, ProfileActivity::class.java).apply {
                putExtra("login", editLogin.text.toString())
                putExtra("fio", editFullName.text.toString())
                putExtra("birth", editBirth.text.toString())
                putExtra("gender", gender)
            }
            startActivity(intent)
        }

        savedInstanceState?.let {
            editLogin.setText(it.getString(KEY_LOGIN, ""))
            editFullName.setText(it.getString(KEY_FIO, ""))
            editBirth.setText(it.getString(KEY_BIRTH, ""))
            val gid = it.getInt(KEY_GENDER, -1)
            if (gid != -1) radioGender.check(gid)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.i(TAG, "onSaveInstanceState")
        outState.putString(KEY_LOGIN, editLogin.text.toString())
        outState.putString(KEY_FIO, editFullName.text.toString())
        outState.putString(KEY_BIRTH, editBirth.text.toString())
        outState.putInt(KEY_GENDER, radioGender.checkedRadioButtonId)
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
        Log.i(TAG, "onPause");
        super.onPause()
    }

    override fun onStop() {
        Log.i(TAG, "onStop");
        super.onStop()
    }

    override fun onRestart() {
        super.onRestart();
        Log.i(TAG, "onRestart")
    }

    override fun onDestroy() {
        Log.i(TAG, "onDestroy");
        super.onDestroy()
    }

    companion object {
        private const val TAG = "RegisterActivity"
        private const val KEY_LOGIN = "login"
        private const val KEY_FIO = "fio"
        private const val KEY_BIRTH = "birth"
        private const val KEY_GENDER = "gender"
    }
}