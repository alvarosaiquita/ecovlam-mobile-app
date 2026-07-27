package com.ecovlan

import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class InitDb:SQLiteOpenHelper(AppReciclador.CONTEXT, AppReciclador.DB_NAME, null, AppReciclador.VERSION) {

    val qryCreaTabla ="CREATE TABLE ${AppReciclador.TB_RECICLADOR}(" +
            "${Contract.Recicladores.ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
            "${Contract.Recicladores.NOMBRE} TEXT NOT NULL," +
            "${Contract.Recicladores.APELLIDO} TEXT NOT NULL," +
            "${Contract.Recicladores.DNI} TEXT NOT NULL," +
            "${Contract.Recicladores.CORREO} TEXT NOT NULL," +
            "${Contract.Recicladores.PUNTOS} TEXT NOT NULL; "

    override fun onCreate(db: SQLiteDatabase?) {
        db!!.execSQL(qryCreaTabla)

    }

    override fun onUpgrade(db: SQLiteDatabase?, p1: Int, p2: Int) {

    }
}