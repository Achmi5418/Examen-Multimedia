package com.example.examen_multimedia

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examen_multimedia.databinding.ActivityMainBinding

// Pantalla principal con la lista de incidencias.
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adaptador: IncidenciaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { vista, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        configurarLista()
        configurarSwipeRefresh()
    }

    override fun onResume() {
        super.onResume()
        actualizarLista()
    }

    // Prepara el RecyclerView y el click de cada tarjeta.
    private fun configurarLista() {
        adaptador = IncidenciaAdapter { incidencia -> abrirDetalle(incidencia) }
        binding.recyclerIncidencias.layoutManager = LinearLayoutManager(this)
        binding.recyclerIncidencias.adapter = adaptador
        binding.recyclerIncidencias.setHasFixedSize(true)
    }

    // Al deslizar se vuelve a ordenar la lista.
    private fun configurarSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            actualizarLista()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun actualizarLista() {
        ordenarIncidencias()
        adaptador.submitList(CargarEjemplos.incidencias.toList())
    }

    // Primero las pendientes y, dentro de cada grupo, las más recientes.
    private fun ordenarIncidencias() {
        CargarEjemplos.incidencias.sortWith(
            compareBy<Incidencia> { it.resuelta }
                .thenByDescending { fechaEnNumero(it) }
                .thenByDescending { it.hora }
        )
    }

    // Convierte dd/MM/yyyy en un número para poder ordenar.
    private fun fechaEnNumero(incidencia: Incidencia): Int {
        val partes = incidencia.fecha.split("/")
        val dia = partes[0].toIntOrNull() ?: 0
        val mes = partes[1].toIntOrNull() ?: 0
        val anio = partes[2].toIntOrNull() ?: 0
        return anio * 10000 + mes * 100 + dia
    }

    @Suppress("DEPRECATION")
    private fun abrirDetalle(incidencia: Incidencia) {
        val intent = Intent(this, IncidenciaDetalleActivity::class.java)
        intent.putExtra(IncidenciaDetalleActivity.EXTRA_INCIDENCIA, incidencia)
        startActivityForResult(intent, PETICION_DETALLE)
    }

    @Suppress("DEPRECATION")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PETICION_DETALLE && resultCode == Activity.RESULT_OK) {
            val actualizada = data?.getSerializableExtra(
                IncidenciaDetalleActivity.EXTRA_INCIDENCIA,
                Incidencia::class.java
            )

            if (actualizada != null) {
                val indice = CargarEjemplos.incidencias.indexOfFirst { it.id == actualizada.id }
                if (indice >= 0) {
                    CargarEjemplos.incidencias[indice] = actualizada
                }
                actualizarLista()
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_nueva_incidencia) {
            startActivity(Intent(this, NuevaIncidenciaActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    companion object {
        private const val PETICION_DETALLE = 1
    }
}
