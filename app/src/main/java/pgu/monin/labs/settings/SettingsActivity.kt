package pgu.monin.labs.settings

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import pgu.monin.labs.R
import androidx.core.content.edit

class SettingsActivity : AppCompatActivity() {

    private val prefs by lazy { getSharedPreferences("settings", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        Log.i(TAG, "onCreate")

        val radioTheme = findViewById<RadioGroup>(R.id.radioTheme)
        val radioLight = findViewById<RadioButton>(R.id.radioLight)
        val radioDark = findViewById<RadioButton>(R.id.radioDark)

        when (AppCompatDelegate.getDefaultNightMode()) {
            AppCompatDelegate.MODE_NIGHT_YES -> radioDark.isChecked = true
            else -> radioLight.isChecked = true
        }

        radioTheme.setOnCheckedChangeListener { _, id ->
            val mode = when (id) {
                R.id.radioDark -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_NO
            }
            Log.i(TAG, "theme changed: $mode")
            prefs.edit { putInt(KEY_THEME, mode) }
            AppCompatDelegate.setDefaultNightMode(mode)
        }

        findViewById<Button>(R.id.buttonReturnMenu).setOnClickListener {
            onBackPressed()
        }
    }

    companion object {
        private const val TAG = "SettingsActivity"
        const val KEY_THEME = "night_mode"
    }
}