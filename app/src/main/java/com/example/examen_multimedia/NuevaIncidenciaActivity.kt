package com.example.examen_multimedia

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examen_multimedia.databinding.ActivityNuevaIncidenciaBinding
import java.util.Calendar

// Formulario para dar de alta una incidencia.
class NuevaIncidenciaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNuevaIncidenciaBinding
    private var fechaSeleccionada = ""
    private var horaSeleccionada = ""
    private var imagenSeleccionada = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNuevaIncidenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        configurarTipos()
        configurarFecha()
        configurarHora()
        configurarImagen()
        binding.botonGuardar.setOnClickListener { guardarIncidencia() }
    }

    // Rellena el desplegable con los tipos de incidencia.
    private fun configurarTipos() {
        val nombres = TipoIncidencia.values().map { getString(nombreTipo(it)) }
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTipo.adapter = adaptador
    }

    private fun configurarFecha() {
        binding.botonFecha.setOnClickListener {
            val hoy = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, anio, mes, dia ->
                    val diaTexto = dia.toString().padStart(2, '0')
                    val mesTexto = (mes + 1).toString().padStart(2, '0')
                    fechaSeleccionada = "$diaTexto/$mesTexto/$anio"
                    binding.botonFecha.text = fechaSeleccionada
                },
                hoy.get(Calendar.YEAR),
                hoy.get(Calendar.MONTH),
                hoy.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun configurarHora() {
        binding.botonHora.setOnClickListener {
            val ahora = Calendar.getInstance()

            TimePickerDialog(
                this,
                { _, hora, minuto ->
                    val horaTexto = hora.toString().padStart(2, '0')
                    val minutoTexto = minuto.toString().padStart(2, '0')
                    horaSeleccionada = "$horaTexto:$minutoTexto"
                    binding.botonHora.text = horaSeleccionada
                },
                ahora.get(Calendar.HOUR_OF_DAY),
                ahora.get(Calendar.MINUTE),
                true
            ).show()
        }
    }

    // Abre un diálogo con las imágenes disponibles.
    private fun configurarImagen() {
        binding.botonSeleccionarImagen.setOnClickListener {
            val imagenes = mapOf(
                getString(R.string.tipo_proyector) to R.drawable.foto_proyector,
                getString(R.string.tipo_conexion) to R.drawable.foto_conexion,
                getString(R.string.tipo_impresora) to R.drawable.foto_impresora,
                getString(R.string.tipo_pantalla_digital) to R.drawable.foto_pantalla_digital,
                getString(R.string.tipo_software) to R.drawable.foto_software,
                getString(R.string.tipo_periferico) to R.drawable.foto_periferico,
                getString(R.string.tipo_monitor) to R.drawable.foto_monitor
            )
            val nombres = imagenes.keys.toList()

            AlertDialog.Builder(this)
                .setTitle(R.string.seleccionar_imagen)
                .setItems(nombres.toTypedArray()) { _, posicion ->
                    imagenSeleccionada = imagenes.getValue(nombres[posicion])
                    binding.imagenSeleccionada.setImageResource(imagenSeleccionada)
                }
                .show()
        }
    }

    private fun guardarIncidencia() {
        val titulo = binding.editTitulo.text.toString().trim()
        val equipo = binding.editEquipo.text.toString().trim()
        val descripcion = binding.editDescripcion.text.toString().trim()

        if (titulo.isEmpty() || equipo.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, R.string.error_campos_obligatorios, Toast.LENGTH_SHORT).show()
            return
        }

        if (fechaSeleccionada.isEmpty() || horaSeleccionada.isEmpty()) {
            Toast.makeText(this, R.string.error_fecha_hora, Toast.LENGTH_SHORT).show()
            return
        }

        if (imagenSeleccionada == 0) {
            Toast.makeText(this, R.string.error_imagen, Toast.LENGTH_SHORT).show()
            return
        }

        val nueva = Incidencia(
            id = (CargarEjemplos.incidencias.maxOfOrNull { it.id } ?: 0L) + 1L,
            titulo = titulo,
            equipoAula = equipo,
            descripcion = descripcion,
            fecha = fechaSeleccionada,
            hora = horaSeleccionada,
            resuelta = false,
            tipo = TipoIncidencia.values()[binding.spinnerTipo.selectedItemPosition],
            imagen = imagenSeleccionada
        )

        CargarEjemplos.incidencias.add(nueva)
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
