package com.example.examen_multimedia

// Lista compartida de incidencias y carga de los datos de ejemplo.
object CargarEjemplos {

    val incidencias = mutableListOf<Incidencia>()

    init {
        cargarDatosEjemplo()
    }

    private fun cargarDatosEjemplo() {
        incidencias.addAll(
            listOf(
                Incidencia(
                    id = 1L,
                    titulo = "Proyector sin imagen",
                    equipoAula = "Aula 12",
                    descripcion = "El proyector no muestra señal desde el portátil del docente.",
                    fecha = "27/11/2026",
                    hora = "10:35",
                    resuelta = false,
                    tipo = TipoIncidencia.PROYECTOR
                ),
                Incidencia(
                    id = 2L,
                    titulo = "Wi-Fi intermitente",
                    equipoAula = "Laboratorio A",
                    descripcion = "La conexión inalámbrica se cae cada pocos minutos.",
                    fecha = "26/11/2026",
                    hora = "12:10",
                    resuelta = true,
                    tipo = TipoIncidencia.CONEXION
                ),
                Incidencia(
                    id = 3L,
                    titulo = "Impresora atascada",
                    equipoAula = "Sala de profesores",
                    descripcion = "La impresora muestra error de papel atascado.",
                    fecha = "25/11/2026",
                    hora = "09:15",
                    resuelta = false,
                    tipo = TipoIncidencia.IMPRESORA
                ),
                Incidencia(
                    id = 4L,
                    titulo = "Pizarra digital no responde",
                    equipoAula = "Aula 5",
                    descripcion = "El tacto no responde en la zona inferior de la pizarra.",
                    fecha = "24/11/2026",
                    hora = "16:40",
                    resuelta = true,
                    tipo = TipoIncidencia.PANTALLA_DIGITAL
                ),
                Incidencia(
                    id = 5L,
                    titulo = "Windows no inicia",
                    equipoAula = "Aula 3",
                    descripcion = "El equipo se queda en la pantalla de arranque de Windows.",
                    fecha = "23/11/2026",
                    hora = "11:20",
                    resuelta = false,
                    tipo = TipoIncidencia.SOFTWARE
                ),
                Incidencia(
                    id = 6L,
                    titulo = "Ratón sin respuesta",
                    equipoAula = "Aula 8",
                    descripcion = "El ratón inalámbrico no mueve el cursor.",
                    fecha = "22/11/2026",
                    hora = "09:05",
                    resuelta = false,
                    tipo = TipoIncidencia.PERIFERICO
                ),
                Incidencia(
                    id = 7L,
                    titulo = "Monitor sin imagen",
                    equipoAula = "Laboratorio B",
                    descripcion = "El monitor permanece en negro aunque el equipo está encendido.",
                    fecha = "21/11/2026",
                    hora = "13:45",
                    resuelta = true,
                    tipo = TipoIncidencia.MONITOR
                )
            )
        )
    }
}
