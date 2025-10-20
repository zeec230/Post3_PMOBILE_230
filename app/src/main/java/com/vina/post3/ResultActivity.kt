package com.vina.post3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.vina.post3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val age = intent.getStringExtra("age")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")

        binding.resultFullName.text = "Full Name: $fullName"
        binding.resultUsername.text = "Username: $username"
        binding.resultAge.text = "Age: $age"
        binding.resultEmail.text = "Email: $email"
        binding.resultGender.text = "Gender: $gender"

        binding.backButton.setOnClickListener {
            finish()
        }
    }
}
