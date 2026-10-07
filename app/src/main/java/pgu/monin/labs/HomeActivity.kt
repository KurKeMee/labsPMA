package pgu.monin.labs

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        Log.i(TAG, "HelloActivity onCreate")
    }

    companion object { private const val TAG = "HelloActivity" }
}