package com.example.examen_multimedia

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examen_multimedia.databinding.ActivityIncidenciaDetalleBinding

// Pantalla de detalle de una incidencia.
class IncidenciaDetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityIncidenciaDetalleBinding
    private lateinit var incidencia: Incidencia

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityIncidenciaDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        val recibida = intent.getSerializableExtra(EXTRA_INCIDENCIA, Incidencia::class.java)
        if (recibida == null) {
            finish()
            return
        }
        incidencia = recibida

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        mostrarIncidencia()

        binding.botonCambiarEstado.setOnClickListener {
            incidencia = incidencia.copy(resuelta = !incidencia.resuelta)
            mostrarIncidencia()
            devolverResultado()
        }
    }

    // Muestra todos los datos de la incidencia.
    private fun mostrarIncidencia() {
        binding.textTitulo.text = incidencia.titulo
        binding.textEquipo.text = getString(R.string.equipo_aula_valor, incidencia.equipoAula)
        binding.textTipo.text = getString(R.string.tipo_valor, getString(nombreTipo(incidencia.tipo)))
        binding.textFecha.text = getString(R.string.fecha_valor, incidencia.fecha)
        binding.textHora.text = getString(R.string.hora_valor, incidencia.hora)
        binding.textDescripcion.text = incidencia.descripcion
        binding.imagenIncidencia.setImageResource(incidencia.imagen)

        if (incidencia.resuelta) {
            binding.textEstado.text = getString(R.string.estado_resuelta)
            binding.textEstado.setBackgroundResource(R.drawable.bg_estado_resuelta)
            binding.textEstado.setTextColor(getColor(R.color.white))
            binding.botonCambiarEstado.text = getString(R.string.boton_marcar_pendiente)
        } else {
            binding.textEstado.text = getString(R.string.estado_pendiente)
            binding.textEstado.setBackgroundResource(R.drawable.bg_estado)
            binding.textEstado.setTextColor(getColor(R.color.black))
            binding.botonCambiarEstado.text = getString(R.string.boton_marcar_resuelta)
        }
    }

    // Devuelve la incidencia actualizada a MainActivity.
    private fun devolverResultado() {
        val resultado = Intent()
        resultado.putExtra(EXTRA_INCIDENCIA, incidencia)
        setResult(Activity.RESULT_OK, resultado)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_INCIDENCIA = "incidencia"
    }
}
