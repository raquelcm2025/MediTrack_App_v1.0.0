package com.app.meditrackappv100.ui

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.app.meditrackappv100.R
import com.app.meditrackappv100.data.model.Control
import com.app.meditrackappv100.data.repo.ControlRepo
import com.app.meditrackappv100.util.ImcUtils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ControlRegistroActivity : AppCompatActivity() {

    private lateinit var repo: ControlRepo
    private lateinit var etNombre: EditText
    private lateinit var etEdad: EditText
    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var etPresion: EditText
    private lateinit var etComentario: EditText
    private lateinit var btnGuardar: Button
    private lateinit var btnVolver: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_control_registro)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Nuevo Control"

        repo = ControlRepo(this)

        etNombre = findViewById(R.id.etNombre)
        etEdad = findViewById(R.id.etEdad)
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        etPresion = findViewById(R.id.etPresion)
        etComentario = findViewById(R.id.etComentario)
        btnGuardar = findViewById(R.id.btnGuardar)
        btnVolver = findViewById(R.id.btnVolverLista)

        btnGuardar.setOnClickListener { guardarRegistro() }

        btnVolver.setOnClickListener { finish() }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun guardarRegistro() {
        if (!validarYMarcarErrores()) return

        val nombre = etNombre.text.toString().trim()
        val edad = etEdad.text.toString().toInt()
        val peso = etPeso.text.toString().replace(',', '.').toDouble()
        val altura = etAltura.text.toString().replace(',', '.').toDouble()
        val presion = etPresion.text.toString().trim()
        val comentario = etComentario.text.toString().trim()

        val imc = ImcUtils.calcularImc(peso, altura)
        val fecha = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

        val control = Control(
            nombre = nombre,
            edad = edad,
            peso = peso,
            altura = altura,
            presion = presion,
            comentario = comentario,
            imc = imc,
            fecha = fecha,
            hora = hora
        )

        repo.insert(control)
        mostrarDialogoRegistroExitoso()
    }

    private fun mostrarDialogoRegistroExitoso() {
        val v = layoutInflater.inflate(R.layout.dialog_registro_exitoso, null)
        val dialog = AlertDialog.Builder(this).setView(v).create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        v.findViewById<Button>(R.id.btnAceptar).setOnClickListener {
            dialog.dismiss()
            finish()
        }
        dialog.show()
    }

    private fun validarYMarcarErrores(): Boolean {
        var ok = true
        fun setErr(et: EditText, msg: String?) { et.error = msg; if (msg != null) ok = false }

        val nombre = etNombre.text.toString().trim()
        setErr(etNombre, when {
            nombre.length < 6 -> "Mínimo 6 caracteres"
            !Regex("^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]+$").matches(nombre) -> "Solo letras y espacios"
            else -> null
        })

        val edad = etEdad.text.toString().toIntOrNull()
        setErr(etEdad, if (edad == null || edad !in 1..120) "Edad inválida (1-120)" else null)

        val peso = etPeso.text.toString().replace(',', '.').toDoubleOrNull()
        setErr(etPeso, if (peso == null || peso !in 1.0..500.0) "Peso inválido (≥ 1.0)" else null)

        val altura = etAltura.text.toString().replace(',', '.').toDoubleOrNull()
        setErr(etAltura, if (altura == null || altura !in 0.50..2.50) "Altura inválida (0.50–2.50 m)" else null)

        val presion = etPresion.text.toString()
        val m = Regex("""^\s*(\d{2,3})\s*/\s*(\d{2,3})\s*$""").find(presion)
        setErr(etPresion, if (m == null) "Formato 120/80" else {
            val sis = m.groupValues[1].toInt()
            val dia = m.groupValues[2].toInt()
            if (sis !in 70..250 || dia !in 40..150 || sis <= dia) "Valores fuera de rango" else null
        })

        val comentario = etComentario.text.toString().trim()
        setErr(etComentario, if (comentario.isEmpty()) "Comentario obligatorio" else null)

        return ok
    }
}
