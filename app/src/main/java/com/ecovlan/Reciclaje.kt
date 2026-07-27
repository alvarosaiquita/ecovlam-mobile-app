package com.ecovlan

import android.os.Parcel
import android.os.Parcelable

data class Reciclaje(val material:String, val cantidad:Int, val puntos:Int) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readInt()!!,
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(material)
        parcel.writeInt(cantidad)
        parcel.writeInt(puntos)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Reciclaje> {
        override fun createFromParcel(parcel: Parcel): Reciclaje {
            return Reciclaje(parcel)
        }

        override fun newArray(size: Int): Array<Reciclaje?> {
            return arrayOfNulls(size)
        }
    }
}
