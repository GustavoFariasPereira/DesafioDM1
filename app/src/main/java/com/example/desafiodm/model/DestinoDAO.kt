package com.example.desafiodm.model

interface DestinoDAO {
    fun postDestinos(destino: destino)
    fun getDestinos():List<destino>
}