package com.ecovlan

import android.provider.BaseColumns

class Contract {
    //Aqui definimos los campos de la tabla de Reciclador
    class Recicladores: BaseColumns{
        companion object{
            val ID = "id"
            val NOMBRE = "nombre"
            val APELLIDO = "apellido"
            val DNI = "dni"
            val CORREO = "correo"
            val PUNTOS = "puntos"
        }
    }

}