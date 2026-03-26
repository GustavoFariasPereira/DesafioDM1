package com.example.desafiodm.model

class DestinoDAOIMPL: DestinoDAO {
    companion object {
        private val destinos = mutableListOf<destino>()
    }

    override fun postDestinos(destino: destino) {
        destinos.add(destino)
    }

    override fun getDestinos(): List<destino> {
        return destinos
    }
}