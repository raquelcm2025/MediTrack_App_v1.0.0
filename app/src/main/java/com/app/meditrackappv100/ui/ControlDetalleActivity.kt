package com.app.meditrackappv100.ui

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.app.meditrackappv100.R
import com.app.meditrackappv100.data.model.Control
import com.app.meditrackappv100.data.repo.ControlRepo
import com.app.meditrackappv100.util.ImcUtils

class ControlDetalleActivity : AppCompatActivity() {

    private lateinit var repo: ControlRepo
    private var controlId: Long = -1L

    private lateinit var tvFecha: TextView
    private lateinit var tvHora: TextView
    private lateinit var tvNombre: TextView
    private lateinit var tvEdad: TextView
    private lateinit var tvAltura: TextView
    private lateinit var tvPresion: TextView
    private lateinit var tvComentario: TextView
    private lateinit var tvImc: TextView
    private lateinit var btnEliminar: Button
    private lateinit var btnVolver: ImageView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_control_detalle)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        tvFecha = findViewById(R.id.tvFechaDetalle)
        tvHora = findViewById(R.id.tvHoraDetalle)
        tvNombre = findViewById(R.id.tvNombreDetalle)
        tvEdad = findViewById(R.id.tvEdadDetalle)
        tvAltura = findViewById(R.id.tvAlturaDetalle)
        tvPresion = findViewById(R.id.tvPresionDetalle)
        tvComentario = findViewById(R.id.tvComentarioDetalle)
        tvImc = findViewById(R.id.tvImcDetalle)
        btnEliminar = findViewById(R.id.btnEliminar)
        btnVolver = findViewById(R.id.btnVolverLista)




        repo = ControlRepo(this)

        controlId = intent.getLongExtra("control_id", -1L)
        if (controlId == -1L) {
            Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        cargarDetalle()

        btnEliminar.setOnClickListener {
            mostrarDialogoEliminar()
        }

        btnVolver.setOnClickListener { finish() }

    }

    override fun onResume() {
        super.onResume()
        cargarDetalle()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun cargarDetalle() {
        val c = repo.get(controlId)
        if (c == null) {
            Toast.makeText(this, "No se encontró el registro", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        mostrarControl(c)
    }

    private fun mostrarControl(c: Control) {
        tvFecha.text = "${c.fecha}"
        tvHora.text = "${c.hora}"
        tvNombre.text = "${c.nombre}"
        tvEdad.text = "${c.edad}"
        tvAltura.text = "%.2f m".format(c.altura)
        tvPresion.text = "${c.presion} mm Hg"
        tvComentario.text = if (c.comentario.isNullOrBlank()) "Sin comentario"
        else "${c.comentario}"
        val clas = ImcUtils.clasificar(c.imc)
        tvImc.text = "$clas"
    }

    private fun mostrarDialogoEliminar() {
        val v = layoutInflater.inflate(R.layout.dialog_eliminar, null)
        val dialog = AlertDialog.Builder(this).setView(v).create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        v.findViewById<Button>(R.id.btnCancelar).setOnClickListener { dialog.dismiss() }
        v.findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            val filas = repo.delete(controlId)
            Toast.makeText(
                this,
                if (filas > 0) "Registro eliminado" else "No se pudo eliminar",
                Toast.LENGTH_SHORT
            ).show()
            dialog.dismiss()
            finish()
        }
        dialog.show()
    }
}
