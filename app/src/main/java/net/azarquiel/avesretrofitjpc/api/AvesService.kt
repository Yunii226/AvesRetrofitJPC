package net.azarquiel.avesretrofitjpc.api

import kotlinx.coroutines.Deferred
import net.azarquiel.avesretrofitjpc.model.ComentarioPost
import net.azarquiel.avesretrofitjpc.model.Respuesta
import net.azarquiel.avesretrofitjpc.model.Usuario
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface AvesService {

    @GET("zonas")
    fun getZonas(): Deferred<Response<Respuesta>>

    @GET("zona/{idzona}/recursos")
    fun getRecursosByZona(@Path("idzona") idzona: Int): Deferred<Response<Respuesta>>

    @GET("recurso/{idrecurso}/comentarios")
    fun getComentariosByRecurso(@Path("idrecurso") idrecurso: Int): Deferred<Response<Respuesta>>

    @GET("usuario")
    fun getDataUsuarioPorNickPass(
        @Query("nick") nick: String,
        @Query("pass") pass: String
    ): Deferred<Response<Respuesta>>

    // post con objeto => @Body
    @POST("usuario")
    fun saveUsuario(@Body usuario: Usuario): Deferred<Response<Respuesta>>

    @POST("recurso/{idrecurso}/comentario")
    fun postComentario(
        @Path("idrecurso") idrecurso: Int,
        @Body comentario: ComentarioPost
    ): Deferred<Response<Respuesta>>


}