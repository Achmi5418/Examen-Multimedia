package com.example.examen_multimedia

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.examen_multimedia.databinding.ItemIncidenciaBinding

// Adaptador que muestra cada incidencia en una tarjeta.
class IncidenciaAdapter(
    private val alPulsar: (Incidencia) -> Unit
) : ListAdapter<Incidencia, IncidenciaAdapter.IncidenciaViewHolder>(ComparadorIncidencias) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncidenciaViewHolder {
        val binding = ItemIncidenciaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return IncidenciaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IncidenciaViewHolder, position: Int) {
        holder.enlazar(getItem(position))
    }

    inner class IncidenciaViewHolder(
        private val binding: ItemIncidenciaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun enlazar(incidencia: Incidencia) {
            val contexto = binding.root.context

            binding.imageIncidencia.setImageResource(incidencia.imagen)
            binding.textTitulo.text = incidencia.titulo
            binding.textEquipo.text = incidencia.equipoAula
            binding.textFechaHora.text = contexto.getString(
                R.string.fecha_hora,
                incidencia.fecha,
                incidencia.hora
            )

            // Cambia la pastilla según el estado.
            if (incidencia.resuelta) {
                binding.textEstado.text = contexto.getString(R.string.estado_resuelta)
                binding.textEstado.setBackgroundResource(R.drawable.bg_estado_resuelta)
                binding.textEstado.setTextColor(contexto.getColor(R.color.white))
            } else {
                binding.textEstado.text = contexto.getString(R.string.estado_pendiente)
                binding.textEstado.setBackgroundResource(R.drawable.bg_estado)
                binding.textEstado.setTextColor(contexto.getColor(R.color.black))
            }

            binding.root.setOnClickListener { alPulsar(incidencia) }
        }
    }
}

// Compara las incidencias para que la lista se actualice sin parpadeos.
private object ComparadorIncidencias : DiffUtil.ItemCallback<Incidencia>() {

    override fun areItemsTheSame(oldItem: Incidencia, newItem: Incidencia): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Incidencia, newItem: Incidencia): Boolean {
        return oldItem == newItem
    }
}
