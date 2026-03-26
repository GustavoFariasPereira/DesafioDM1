package com.example.desafiodm.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.desafiodm.R
import com.example.desafiodm.adapter.DestinoAdapter
import com.example.desafiodm.model.DestinoDAOIMPL

class Tela3Activity : AppCompatActivity(R.layout.activity_tela3) {
    private val dao = DestinoDAOIMPL()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val rvLista = findViewById<RecyclerView>(R.id.rcv_listaDestino)
        val destinos = dao.getDestinos()
        val btnExplorar = findViewById<Button>(R.id.btn_explorar)
        val btnExcluir = findViewById<Button>(R.id.btn_excluir)
        val txvURL = findViewById<TextView>(R.id.txv_url)


        rvLista.layoutManager = LinearLayoutManager(this)
        rvLista.adapter = DestinoAdapter(destinos)

        btnExplorar.setOnClickListener{
            val intent = Intent(this, Tela4Activity::class.java)
            intent.putExtra("URL_KEY", txvURL.text.toString())
            startActivity(intent)
        }
        btnExcluir.setOnClickListener{

        }
    }
}