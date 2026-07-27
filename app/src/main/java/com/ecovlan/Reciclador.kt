package com.ecovlan

import android.os.Parcel
import android.os.Parcelable

data class Reciclador(val correo:String, val nombreUsuario:String, val DNI:Int) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(correo)
        parcel.writeString(nombreUsuario)
        parcel.writeInt(DNI)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Reciclador> {
        override fun createFromParcel(parcel: Parcel): Reciclador {
            return Reciclador(parcel)
        }

        override fun newArray(size: Int): Array<Reciclador?> {
            return arrayOfNulls(size)
        }
    }
}
