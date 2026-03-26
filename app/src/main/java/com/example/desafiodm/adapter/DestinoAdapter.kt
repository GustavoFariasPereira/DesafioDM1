package com.example.desafiodm.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.desafiodm.R
import com.example.desafiodm.model.destino
import org.w3c.dom.Text

class DestinoAdapter(private val listaDestinos: List<destino>) :
    RecyclerView.Adapter<DestinoAdapter.DestinoViewHolder>() {

        // 1. ViewHolder: Segura as referências das views de um item
        class DestinoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val txvDestino: TextView = view.findViewById(R.id.txv_destino)
            val txvRegiao: TextView = view.findViewById(R.id.txv_regiao)
            val txvUrl: TextView = view.findViewById(R.id.txv_url)
        }

        // 2. Infla o layout do item (XML -> View)
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinoViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.activity_tela3, parent, false)
            return DestinoViewHolder(view)
        }

        // 3. Vincula os dados do produto específico às views
        // No onBindViewHolder do seu Adapter:
        override fun onBindViewHolder(holder: DestinoViewHolder, position: Int) {
            val destino = listaDestinos[position]

            holder.txvDestino.text = destino.nome_destino
            holder.txvRegiao.text = destino.pais_regiao
            holder.txvUrl.text = destino.url

        }

        override fun getItemCount(): Int = listaDestinos.size
    }
