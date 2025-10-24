package com.app.meditrackappv100.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.meditrackappv100.R
import com.app.meditrackappv100.data.model.Control
import com.app.meditrackappv100.data.repo.ControlRepo

class ControlListaActivity : AppCompatActivity() {

    private lateinit var repo: ControlRepo
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ControlAdapter
    private val datos = mutableListOf<Control>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_control_lista)

        repo = ControlRepo(this)

        recycler = findViewById(R.id.rvControles)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = ControlAdapter(datos) { control ->
            val i = Intent(this, ControlDetalleActivity::class.java)
            i.putExtra("control_id", control.id ?: -1L)
            startActivity(i)
        }
        recycler.adapter = adapter

        findViewById<Button>(R.id.btnAgregar).setOnClickListener {
            startActivity(Intent(this, ControlRegistroActivity::class.java))
        }

        sembrarDatosDePruebaSiEsNecesario()
    }

    override fun onResume() {
        super.onResume()
        cargarLista()
    }

    private fun cargarLista() {
        val lista = repo.list()
        datos.clear()
        datos.addAll(lista)
        adapter.notifyDataSetChanged()
    }

    private fun sembrarDatosDePruebaSiEsNecesario() {
        val prefs = getSharedPreferences("meditrack_prefs", MODE_PRIVATE)
        val yaSembrado = prefs.getBoolean("seed_done", false)
        if (yaSembrado) return

        if (repo.list().isEmpty()) {
            val hoyFecha = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
            val ahoraHora = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())

            val demo = listOf(
                Control(null, "Juan Pérez Gómez", 32, 72.0, 1.75, "120/80", "Me sentí agotado", 72.0 / (1.75 * 1.75), hoyFecha, ahoraHora),
                Control(null, "María López Palma", 41, 64.5, 1.62, "118/76", "Me sentí cansada", 64.5 / (1.62 * 1.62), hoyFecha, ahoraHora),
                Control(null, "Carlos Ruiz Moreno", 28, 85.0, 1.78, "130/85", "Me sentí deprimido", 85.0 / (1.78 * 1.78), hoyFecha, ahoraHora),
            )

            demo.forEach { repo.insert(it) }
            prefs.edit().putBoolean("seed_done", true).apply()
        }
    }
}
