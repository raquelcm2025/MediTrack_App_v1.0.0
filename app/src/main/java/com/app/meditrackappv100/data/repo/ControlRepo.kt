package com.app.meditrackappv100.data.repo

import android.content.Context
import com.app.meditrackappv100.data.db.ControlDao
import com.app.meditrackappv100.data.db.MediTrackDbHelper
import com.app.meditrackappv100.data.model.Control

class ControlRepo(context: Context) {
    private val dao = ControlDao(MediTrackDbHelper(context))

    fun insert(control: Control): Long = dao.insert(control)
    fun list(): List<Control> = dao.list()
    fun get(id: Long): Control? = dao.get(id)
    fun delete(id: Long): Int = dao.delete(id)
}
