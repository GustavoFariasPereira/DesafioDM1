package com.example.desafiodm.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.desafiodm.R

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvUsuario = findViewById<EditText>(R.id.edt_usuario)
        val txvSenha = findViewById<EditText>(R.id.edt_senha)
        val btnLogar = findViewById<Button>(R.id.btn_logar)


        btnLogar.setOnClickListener {
            if (txvUsuario.text.toString() == "admin" && txvSenha.text.toString() == "admin") {
                val intent = Intent(this, Tela2Activity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Credênciais inválidas!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
