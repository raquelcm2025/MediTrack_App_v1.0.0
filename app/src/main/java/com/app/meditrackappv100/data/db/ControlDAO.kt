package com.app.meditrackappv100.data.db

import android.content.ContentValues
import com.app.meditrackappv100.data.model.Control

class ControlDao(private val helper: MediTrackDbHelper) {

    fun insert(c: Control): Long {
        val db = helper.writableDatabase
        val values = ContentValues().apply {
            put("nombre", c.nombre)
            put("edad", c.edad)
            put("peso", c.peso)
            put("altura", c.altura)
            put("presion", c.presion)
            put("comentario", c.comentario)
            put("imc", c.imc)
            put("fecha", c.fecha)
            put("hora", c.hora)
        }
        return db.insert("controls", null, values)
    }

    fun list(): List<Control> {
        val db = helper.readableDatabase
        val cur = db.query("controls", null, null, null, null, null, "fecha DESC, hora DESC")
        val out = mutableListOf<Control>()
        cur.use {
            while (it.moveToNext()) {
                out.add(
                    Control(
                        id = it.getLong(it.getColumnIndexOrThrow("id")),
                        nombre = it.getString(it.getColumnIndexOrThrow("nombre")),
                        edad = it.getInt(it.getColumnIndexOrThrow("edad")),
                        peso = it.getDouble(it.getColumnIndexOrThrow("peso")),
                        altura = it.getDouble(it.getColumnIndexOrThrow("altura")),
                        presion = it.getString(it.getColumnIndexOrThrow("presion")),
                        comentario = it.getString(it.getColumnIndexOrThrow("comentario")),
                        imc = it.getDouble(it.getColumnIndexOrThrow("imc")),
                        fecha = it.getString(it.getColumnIndexOrThrow("fecha")),
                        hora = it.getString(it.getColumnIndexOrThrow("hora"))
                    )
                )
            }
        }
        return out
    }

    fun get(id: Long): Control? {
        val db = helper.readableDatabase
        db.query(
            "controls",
            null,
            "id=?",
            arrayOf(id.toString()),
            null, null, null
        ).use { cur ->
            if (cur.moveToFirst()) {
                return Control(
                    id = cur.getLong(cur.getColumnIndexOrThrow("id")),
                    nombre = cur.getString(cur.getColumnIndexOrThrow("nombre")),
                    edad = cur.getInt(cur.getColumnIndexOrThrow("edad")),
                    peso = cur.getDouble(cur.getColumnIndexOrThrow("peso")),
                    altura = cur.getDouble(cur.getColumnIndexOrThrow("altura")),
                    presion = cur.getString(cur.getColumnIndexOrThrow("presion")),
                    comentario = cur.getString(cur.getColumnIndexOrThrow("comentario")),
                    imc = cur.getDouble(cur.getColumnIndexOrThrow("imc")),
                    fecha = cur.getString(cur.getColumnIndexOrThrow("fecha")),
                    hora = cur.getString(cur.getColumnIndexOrThrow("hora"))
                )
            }
        }
        return null
    }

    fun delete(id: Long): Int {
        val db = helper.writableDatabase
        return db.delete("controls", "id=?", arrayOf(id.toString()))
    }
}
