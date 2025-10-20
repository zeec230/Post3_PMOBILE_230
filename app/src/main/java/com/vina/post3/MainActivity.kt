package com.vina.post3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.vina.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitButton.setOnClickListener {
            val fullName = binding.fullName.text.toString()
            val username = binding.username.text.toString()
            val age = binding.age.text.toString()
            val email = binding.email.text.toString()
            val password = binding.password.text.toString()
            val confirmPassword = binding.confirmPassword.text.toString()

            val gender = when {
                binding.radioMale.isChecked -> "Laki-laki"
                binding.radioFemale.isChecked -> "Perempuan"
                else -> ""
            }

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ResultActivity::class.java).apply {
                    putExtra("fullName", fullName)
                    putExtra("username", username)
                    putExtra("age", age)
                    putExtra("email", email)
                    putExtra("gender", gender)
                }
                startActivity(intent)
            }
        }
    }
}
