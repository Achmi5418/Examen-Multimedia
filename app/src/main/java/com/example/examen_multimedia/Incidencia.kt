package com.example.examen_multimedia

import androidx.annotation.StringRes
import java.io.Serializable

// Tipos de incidencia que puede tener un equipo o aula.
enum class TipoIncidencia {
    PROYECTOR,
    CONEXION,
    IMPRESORA,
    PANTALLA_DIGITAL,
    SOFTWARE,
    PERIFERICO,
    MONITOR
}

// Modelo de datos de una incidencia.
data class Incidencia(
    val id: Long,
    val titulo: String,
    val equipoAula: String,
    val descripcion: String,
    val fecha: String,
    val hora: String,
    val resuelta: Boolean,
    val tipo: TipoIncidencia,
    val imagen: Int = imagenPorTipo(tipo)
) : Serializable

// Devuelve el texto del tipo de incidencia.
@StringRes
fun nombreTipo(tipo: TipoIncidencia): Int = when (tipo) {
    TipoIncidencia.PROYECTOR -> R.string.tipo_proyector
    TipoIncidencia.CONEXION -> R.string.tipo_conexion
    TipoIncidencia.IMPRESORA -> R.string.tipo_impresora
    TipoIncidencia.PANTALLA_DIGITAL -> R.string.tipo_pantalla_digital
    TipoIncidencia.SOFTWARE -> R.string.tipo_software
    TipoIncidencia.PERIFERICO -> R.string.tipo_periferico
    TipoIncidencia.MONITOR -> R.string.tipo_monitor
}

// Devuelve la imagen de ejemplo asociada a cada tipo.
fun imagenPorTipo(tipo: TipoIncidencia): Int = when (tipo) {
    TipoIncidencia.PROYECTOR -> R.drawable.foto_proyector
    TipoIncidencia.CONEXION -> R.drawable.foto_conexion
    TipoIncidencia.IMPRESORA -> R.drawable.foto_impresora
    TipoIncidencia.PANTALLA_DIGITAL -> R.drawable.foto_pantalla_digital
    TipoIncidencia.SOFTWARE -> R.drawable.foto_software
    TipoIncidencia.PERIFERICO -> R.drawable.foto_periferico
    TipoIncidencia.MONITOR -> R.drawable.foto_monitor
}
