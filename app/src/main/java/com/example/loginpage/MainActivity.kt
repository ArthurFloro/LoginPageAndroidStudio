package com.example.loginpage

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate (savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val usuario = findViewById<EditText>(R.id.usuario)
        val senha = findViewById<EditText>(R.id.senha)
        val button = findViewById<Button>(R.id.login)

        button.setOnClickListener {
            val usuario = usuario.text.toString()
            val senha = senha.text.toString()

            if (usuario == "admin" && senha == "1234") {
                Toast.makeText(this, "Login Realizado com sucesso", Toast.LENGTH_SHORT).show()
                // possivel outra tela

                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)

            } else {
                Toast.makeText(this, "Usuario ou senha incorretos", Toast.LENGTH_SHORT).show()
            }
        }

    }


}