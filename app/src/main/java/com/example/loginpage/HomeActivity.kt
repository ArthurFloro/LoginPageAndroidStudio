package com.example.loginpage

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val bemvindo = findViewById<TextView>(R.id.bemvindo)
        bemvindo.text = "Bem vindo DEV front !"

    }

}