package com.ecovlan

import android.os.Parcel
import android.os.Parcelable

data class Canje(val correoReciclador:String, val codigoCanje:String, val fecha:String) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(correoReciclador)
        parcel.writeString(codigoCanje)
        parcel.writeString(fecha)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Canje> {
        override fun createFromParcel(parcel: Parcel): Canje {
            return Canje(parcel)
        }

        override fun newArray(size: Int): Array<Canje?> {
            return arrayOfNulls(size)
        }
    }
}
