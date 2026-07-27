package com.ecovlan

import android.os.Parcel
import android.os.Parcelable

data class Total(val total:String, val cantidad:Int, val puntos:Int) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readInt()!!,
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(total)
        parcel.writeInt(cantidad)
        parcel.writeInt(puntos)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Total> {
        override fun createFromParcel(parcel: Parcel): Total {
            return Total(parcel)
        }

        override fun newArray(size: Int): Array<Total?> {
            return arrayOfNulls(size)
        }
    }
}
