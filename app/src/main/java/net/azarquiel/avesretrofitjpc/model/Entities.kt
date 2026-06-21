package net.azarquiel.avesretrofitjpc.model

data class Zona(var id:Int=0,
                var nombre:String="",
                var localizacion:String="",
                var formaciones_principales:String="",
                var presentacion :String="",
                var geom_lat:String="",
                var geom_lon:String="",
    )

data class Recurso(var id:Int=0,
               var zona:Int=0,
               var titulo:String="",
                var url:String="",
    )

data class Comentario(var id:Int=0,
                   var recurso:Int=0,
                   var nick:String="",
                   var fecha:String="",
                   var comentario:String="",
    )

data class ComentarioPost(
    val usuario: Int,
    val fecha: String,
    val comentario: String
)
data class Usuario(var id:Int=0, var nick:String="", var pass:String="")


data class Respuesta(
    val zonas: List<Zona>,
    val recursos: List<Recurso>,
    val comentarios: List<Comentario>,
    val usuario: Usuario,
    val comentarioPost: ComentarioPost
    )