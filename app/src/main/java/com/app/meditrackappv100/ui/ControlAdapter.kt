package com.app.meditrackappv100.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.app.meditrackappv100.R
import com.app.meditrackappv100.data.model.Control
import com.app.meditrackappv100.util.ImcUtils

class ControlAdapter(
    private val items: MutableList<Control>,
    private val onClick: (Control) -> Unit
) : RecyclerView.Adapter<ControlAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvFecha: TextView = v.findViewById(R.id.tvFecha)
        val tvHora: TextView = v.findViewById(R.id.tvHora)
        val tvPaciente: TextView = v.findViewById(R.id.tvPaciente)
        val tvEdad: TextView = v.findViewById(R.id.tvEdad)
        val tvAltura: TextView = v.findViewById(R.id.tvAltura)
        val tvPresion: TextView = v.findViewById(R.id.tvPresion)
        val tvComentario: TextView = v.findViewById(R.id.tvComentario)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_control, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = items[position]
        val clas = ImcUtils.clasificar(c.imc)

        holder.tvFecha.text = c.fecha
        holder.tvHora.text = c.hora
        holder.tvPaciente.text = c.nombre
        holder.tvEdad.text = "${c.edad} años"
        holder.tvAltura.text = "%.2f m".format(c.altura)
        holder.tvPresion.text = "${c.presion} mm Hg"
        holder.tvComentario.text =c.comentario

        holder.itemView.setOnClickListener { onClick(c) }
    }

    override fun getItemCount(): Int = items.size
}
