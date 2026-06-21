package net.azarquiel.avesretrofitjpc.api

import net.azarquiel.avesretrofitjpc.model.Comentario
import net.azarquiel.avesretrofitjpc.model.ComentarioPost
import net.azarquiel.avesretrofitjpc.model.Recurso
import net.azarquiel.avesretrofitjpc.model.Usuario
import net.azarquiel.avesretrofitjpc.model.Zona

class MainRepository {

    val service = WebAccess.avesService

    suspend fun getZonas(): List<Zona> {
        val webResponse = service.getZonas().await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.zonas
        }
        return emptyList()
    }


    suspend fun getDataUsuarioPorNickPass(nick:String, pass:String): Usuario? {
        val webResponse = service.getDataUsuarioPorNickPass(nick = nick, pass = pass).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.usuario
        }
        return null
    }

    suspend fun saveUsuario(usuario: Usuario): Usuario? {
        val webResponse = service.saveUsuario(usuario).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.usuario
        }
        return null
    }

    suspend fun saveComentario (idrecurso:Int, comentarioPost: ComentarioPost): ComentarioPost? {
        val webResponse = service.postComentario(idrecurso, comentarioPost).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.comentarioPost
        }
        return null
    }

    suspend fun getRecursosByZona(idzona:Int): List<Recurso> {
        val webResponse = service.getRecursosByZona(idzona).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.recursos
        }
        return emptyList()
    }

    suspend fun getComentariosByRecurso(idrecurso:Int): List<Comentario> {
        val webResponse = service.getComentariosByRecurso(idrecurso).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.comentarios
        }
        return emptyList()
    }


}