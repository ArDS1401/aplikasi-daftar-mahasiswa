package id.ac.pnm.daftarhadirtrpl3a

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.concurrent.thread

class LoginActivity : AppCompatActivity(), View.OnClickListener{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editTextEmailAddress = findViewById<EditText>(R.id.editTextEmailAddress)
        val editTextPassword = findViewById<EditText>(R.id.editTextPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)

        buttonLogin.setOnClickListener(this)

        buttonLogin.setOnClickListener{
            val email : String = editTextEmailAddress.text.toString()
            val intentLoginToMain = Intent(this, MainActivity::class.java)

            intentLoginToMain.putExtra("username", email)
            startActivity(intentLoginToMain)

            Toast.makeText(this, "User Login: $email", Toast.LENGTH_SHORT).show()
        }

    }
    override fun onClick(view: View) {
        when(view.id){
            R.id.buttonLogin ->  {
                Toast.makeText(this, "Button Clicked via Interface", Toast.LENGTH_SHORT).show()
            }
        }
    }
}