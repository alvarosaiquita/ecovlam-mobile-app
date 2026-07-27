package com.ecovlan

import android.os.Parcel
import android.os.Parcelable

data class Movimiento(val nombreReciclador:String, val fecha:String, val puntos:String) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nombreReciclador)
        parcel.writeString(fecha)
        parcel.writeString(puntos)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Movimiento> {
        override fun createFromParcel(parcel: Parcel): Movimiento {
            return Movimiento(parcel)
        }

        override fun newArray(size: Int): Array<Movimiento?> {
            return arrayOfNulls(size)
        }
    }
}
