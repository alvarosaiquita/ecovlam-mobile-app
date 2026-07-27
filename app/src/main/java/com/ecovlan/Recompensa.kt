package com.ecovlan

import android.os.Parcel
import android.os.Parcelable

data class Recompensa(val nombreEmprendimiento:String,val descuento:String,val precio:Int,val idEmprendedor:String,val idRecompensa:String,
val idReciclador:String) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readInt(),
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nombreEmprendimiento)
        parcel.writeString(descuento)
        parcel.writeInt(precio)
        parcel.writeString(idEmprendedor)
        parcel.writeString(idRecompensa)
        parcel.writeString(idReciclador)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Recompensa> {
        override fun createFromParcel(parcel: Parcel): Recompensa {
            return Recompensa(parcel)
        }

        override fun newArray(size: Int): Array<Recompensa?> {
            return arrayOfNulls(size)
        }
    }
}
