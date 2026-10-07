package pgu.monin.labs

import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        Log.i(TAG, "RegisterActivity onCreate")

        val editLogin    = findViewById<EditText>(R.id.editLogin)
        val editPassword = findViewById<EditText>(R.id.editPassword)
        val editFullName = findViewById<EditText>(R.id.editFullName)
        val editBirth    = findViewById<EditText>(R.id.editBirthDate)
        val radioGender  = findViewById<RadioGroup>(R.id.radioGender)
        val imageAvatar  = findViewById<ImageView>(R.id.imageAvatar)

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
                R.id.radioMale   -> "М"
                R.id.radioFemale -> "Ж"
                else             -> "не указан"
            }
            Log.i(
                TAG,
                "Register clicked: login=${editLogin.text}, " +
                        "password=${editPassword.text}, " +
                        "fio=${editFullName.text}, " +
                        "birth=${editBirth.text}, " +
                        "gender=$gender"
            )
        }
    }

    companion object { private const val TAG = "RegisterActivity" }
}