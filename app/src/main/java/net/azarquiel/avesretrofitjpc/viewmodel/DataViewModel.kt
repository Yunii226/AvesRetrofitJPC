package net.azarquiel.avesretrofitjpc.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import net.azarquiel.avesretrofitjpc.api.MainRepository
import net.azarquiel.avesretrofitjpc.model.Comentario
import net.azarquiel.avesretrofitjpc.model.ComentarioPost
import net.azarquiel.avesretrofitjpc.model.Recurso
import net.azarquiel.avesretrofitjpc.model.Usuario
import net.azarquiel.avesretrofitjpc.model.Zona

class DataViewModel : ViewModel() {

    private var repository: MainRepository = MainRepository()

    fun getZonas(): MutableLiveData<List<Zona>> {
        val zonas = MutableLiveData<List<Zona>>()
        GlobalScope.launch(Main) {
            zonas.value = repository.getZonas()
        }
        return zonas
    }

    fun getRecursosByZona(idzona: Int):MutableLiveData<List<Recurso>> {
        val recursos= MutableLiveData<List<Recurso>>()
        GlobalScope.launch(Main) {
            recursos.value = repository.getRecursosByZona(idzona)
        }
        return recursos
    }

    fun getComentariosByRecurso(idrecurso: Int):MutableLiveData<List<Comentario>> {
        val comentarios= MutableLiveData<List<Comentario>>()
        GlobalScope.launch(Main) {
            comentarios.value = repository.getComentariosByRecurso(idrecurso)
        }
        return comentarios
    }


    fun getDataUsuarioPorNickPass(nick: String, pass: String):MutableLiveData<Usuario> {
        val usuario= MutableLiveData<Usuario>()
        GlobalScope.launch(Main) {
            usuario.value = repository.getDataUsuarioPorNickPass(nick, pass)
        }
        return usuario
    }

    fun saveUsuario(usuario: Usuario):MutableLiveData<Usuario> {
        val usuarioRespuesta= MutableLiveData<Usuario>()
        GlobalScope.launch(Main) {
            usuarioRespuesta.value = repository.saveUsuario(usuario)
        }
        return usuarioRespuesta
    }

    fun saveComentario(idrecurso: Int, comentarioPost: ComentarioPost):MutableLiveData<ComentarioPost> {
        val comentarioRespuesta= MutableLiveData<ComentarioPost>()
        GlobalScope.launch(Main) {
            comentarioRespuesta.value = repository.saveComentario(idrecurso, comentarioPost)
        }
        return comentarioRespuesta
    }

}