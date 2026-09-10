package pgu.monin.labs

import android.app.Activity
import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log

class HomeActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG,"$TAG onCreate")

        setContentView(R.layout.activity_project)
    }
}