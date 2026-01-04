package com.example.p_mental.forget_password

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.p_mental.R
import com.google.firebase.auth.FirebaseAuth
import android.util.Patterns
import android.widget.Toast

class forgetpass : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgetpass)
        val emailEditText = findViewById<EditText>(R.id.email)
        val getpassword = findViewById<Button>(R.id.getpass)

        getpassword.setOnClickListener {
            val userEmail = emailEditText.text.toString()

            if (!isValidEmail(userEmail)) {
                Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val auth = FirebaseAuth.getInstance()
            auth.sendPasswordResetEmail(userEmail)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Password reset email sent successfully
                        // You can show a success message to the user
                        Toast.makeText(this, "Password reset email sent successfully", Toast.LENGTH_SHORT).show()
                    } else {
                        // error occurred
                        Toast.makeText(this, "Failed to send password reset email", Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
