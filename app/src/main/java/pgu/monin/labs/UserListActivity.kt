package pgu.monin.labs

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class UserListActivity : AppCompatActivity() {

    private val users = mutableListOf(
        User("Иванов И.И.", 0xFFEF9A9A.toInt()), User("Петров П.П.", 0xFFA5D6A7.toInt())
    )

    private val avatarColors = listOf(
        0xFFEF9A9A,
        0xFFA5D6A7,
        0xFF90CAF9,
        0xFFFFCC80,
        0xFFCE93D8,
        0xFF80CBC4,
        0xFFF48FB1,
        0xFFB39DDB
    ).map { it.toInt() }

    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_list)
        Log.i(TAG, "UserListActivity onCreate")

        adapter = UserAdapter(this, users)

        val list = findViewById<ListView>(R.id.textList)
        list.adapter = adapter

        list.setOnItemClickListener { _, _, position, _ ->
            Log.i(TAG, "item clicked: ${users[position].name}")
        }

        findViewById<Button>(R.id.buttonAdd).setOnClickListener {
            val newUser = User(
                name = "Пользователь ${users.size + 1}", avatarColor = avatarColors.random()
            )
            users.add(newUser)
            adapter.notifyDataSetChanged()
            Log.i(TAG, "added: ${newUser.name}")
        }

        findViewById<Button>(R.id.buttonReturnMenu).setOnClickListener {
            Log.i(TAG, "return to menu clicked")
            onBackPressedDispatcher.onBackPressed()
        }
    }

    companion object {
        private const val TAG = "UserListActivity"
    }
}