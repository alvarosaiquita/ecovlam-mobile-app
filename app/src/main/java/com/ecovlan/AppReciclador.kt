package com.ecovlan

import android.app.Application
import android.content.Context

class AppReciclador:Application() {

    companion object{
        lateinit var CONTEXT: Context
        val DB_NAME = "RecicladorDb"
        val VERSION = 1
        val TB_RECICLADOR = "TbReciclador" //nombre de la tabla de recicladores

    }

    override fun onCreate() {
        super.onCreate()
        CONTEXT = applicationContext
    }
}