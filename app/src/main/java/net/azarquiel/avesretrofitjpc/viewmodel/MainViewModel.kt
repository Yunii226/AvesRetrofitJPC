package net.azarquiel.avesretrofitjpc.viewmodel

import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import net.azarquiel.avesretrofitjpc.MainActivity
import net.azarquiel.avesretrofitjpc.model.Comentario
import net.azarquiel.avesretrofitjpc.model.ComentarioPost
import net.azarquiel.avesretrofitjpc.model.Recurso
import net.azarquiel.avesretrofitjpc.model.Usuario
import net.azarquiel.avesretrofitjpc.model.Zona
import java.time.LocalDateTime

class MainViewModel(activity: MainActivity) : ViewModel() {
    private val activity: MainActivity = activity


    private val _openDialogLogin = MutableLiveData(false)

    val openDialogLogin: LiveData<Boolean> = _openDialogLogin

    private val _openDialogComentario = MutableLiveData(false)
    val openDialogComentario: LiveData<Boolean> = _openDialogComentario

    private val _zonas = MutableLiveData<List<Zona>>()
    val zonas: LiveData<List<Zona>> = _zonas
    private val _usuario = MutableLiveData<Usuario?>(null)
    val usuario: LiveData<Usuario?> = _usuario

    private val _recursos = MutableLiveData<List<Recurso>>()
    val recursos: LiveData<List<Recurso>> = _recursos

    private val _comentarios = MutableLiveData<List<Comentario>>()
    val comentarios: LiveData<List<Comentario>> = _comentarios


    private var zonaSelected: Zona? = null
    private var recursoSelected: Recurso? = null


    val dataviewModel = ViewModelProvider(activity)[DataViewModel::class.java]

    init {
        getZonas()
    }

    private fun getZonas() {
        dataviewModel.getZonas().observe(activity) {
            it?.let {
                _zonas.value = it
                it.forEach {
                    Log.d("paco" , it.toString())
                }
            }
        }

    }

    fun setZonaSelected(zona: Zona) {
        zonaSelected = zona
    }

    fun getZonaSelected(): Zona? {
        return zonaSelected
    }

    fun getRecursosByZona(idzona: Int) {
        dataviewModel.getRecursosByZona(idzona).observe(activity){
            it?.let {
                _recursos.value = it
            }
        }
    }
    fun setRecursoSelected(recurso: Recurso) {
         recursoSelected = recurso
    }

    fun getRecursoSelected(): Recurso? {
        return recursoSelected
    }

    fun getComentariosByRecurso(idrecurso: Int) {
        dataviewModel.getComentariosByRecurso(idrecurso).observe(activity){
            it?.let {
                _comentarios.value = it
            }
            it.forEach {
                Log.d("paco" , it.toString())
            }
        }
    }

    fun login(nick: String, pass: String) {
        dataviewModel.getDataUsuarioPorNickPass(nick, pass).observe(activity) {
            if (it != null) {
                _usuario.value = it
                Toast.makeText(activity, "Login ok...", Toast.LENGTH_LONG).show()
            } else {
                dataviewModel.saveUsuario(Usuario(0, nick, pass)).observe(activity) { nuevo ->
                    nuevo?.let {
                        _usuario.value = it
                        Toast.makeText(activity, "Register ok...", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun saveComentarioPost(idrecurso: Int, comentarioPost: String) {
        val usuarioActual = _usuario.value
        if (usuarioActual != null) {
            val nuevoComentarioPost = ComentarioPost(
                usuario = usuarioActual.id,
                fecha = LocalDateTime.now().toString(),
                comentario = comentarioPost
            )
            dataviewModel.saveComentario(idrecurso, nuevoComentarioPost).observe(activity) { guardado ->
                guardado?.let {
                    Toast.makeText(activity, "Comentario guardado...", Toast.LENGTH_LONG).show()
                }
            }
        } else {
            Toast.makeText(activity, "Debe iniciar sesión para comentar...", Toast.LENGTH_LONG).show()
        }
    }

    fun logout() {
        _usuario.value = null
    }




    fun setDialogLogin(open: Boolean) {
        _openDialogLogin.value = open
    }



    fun setDialogComentario(open: Boolean) {
        _openDialogComentario.value = open
    }





}