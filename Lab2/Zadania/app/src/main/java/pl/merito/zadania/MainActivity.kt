package pl.merito.zadania

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import pl.merito.zadania.ui.Nawigacja

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("Cykl", "onCreate")
        enableEdgeToEdge()
        setContent {
            MaterialTheme { Nawigacja() }
        }
    }

    override fun onStart() { super.onStart(); Log.d("Cykl", "onStart") }
    override fun onResume() { super.onResume(); Log.d("Cykl", "onResume") }
    override fun onPause() { super.onPause(); Log.d("Cykl", "onPause") }
    override fun onStop() { super.onStop(); Log.d("Cykl", "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("Cykl", "onDestroy") }
}
