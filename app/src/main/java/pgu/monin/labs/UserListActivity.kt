package pgu.monin.labs

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class UserListActivity : AppCompatActivity() {

    private val users = arrayListOf("Иванов И.И.", "Петров П.П.")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_list)
        Log.i(TAG, "UserListActivity onCreate")

        val adapter = ArrayAdapter(
            this,
            R.layout.item_user,
            R.id.itemContent,
            users
        )

        val list = findViewById<ListView>(R.id.textList)
        list.adapter = adapter
        list.setOnItemClickListener { _, _, position, _ ->
            Log.i(TAG, "item clicked: position=$position, value=${users[position]}")
        }

        findViewById<Button>(R.id.buttonAdd).setOnClickListener {
            Log.i(TAG, "buttonAdd clicked")
            users.add("Пользователь ${users.size + 1}")
            adapter.notifyDataSetChanged()
        }
    }

    companion object {
        private const val TAG = "UserListActivity"
    }
}