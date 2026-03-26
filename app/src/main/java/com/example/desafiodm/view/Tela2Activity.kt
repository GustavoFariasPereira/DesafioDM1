package com.example.desafiodm.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.desafiodm.R
import com.example.desafiodm.model.DestinoDAO
import com.example.desafiodm.model.DestinoDAOIMPL
import com.example.desafiodm.model.destino

class Tela2Activity : AppCompatActivity(R.layout.activity_tela2) {
    private val dao = DestinoDAOIMPL()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtDestino = findViewById<EditText>(R.id.edt_destino)
        val edtRegiao = findViewById<EditText>(R.id.edt_pais)
        val edtURL = findViewById<EditText>(R.id.edt_url)
        val edtVer = findViewById<TextView>(R.id.txv_ver)
        val btnSalva = findViewById<Button>(R.id.btn_salvar)

        btnSalva.setOnClickListener{
            val destino1 = destino(edtDestino.text.toString(), edtRegiao.text.toString(), edtURL.text.toString())
            dao.postDestinos(destino1)
            Toast.makeText(this,"Enviado com sucesso!", Toast.LENGTH_SHORT).show()
            edtDestino.text.clear()
            edtRegiao.text.clear()
            edtURL.text.clear()
        }
        edtVer.setOnClickListener{
            val intent = Intent(this, Tela3Activity::class.java)
            startActivity(intent)
        }
    }
}