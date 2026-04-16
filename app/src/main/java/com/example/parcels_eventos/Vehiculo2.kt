package com.example.parcels_eventos

import android.os.Parcel
import android.os.Parcelable

data class Vehiculo2(
    val marca: String?,
    val modelo: String?,
    val anio: Int
) : Parcelable {

    // 1. El constructor que lee los datos en el MISMO ORDEN que se escriben
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readInt()
    )

    // 2. Escribir los datos al Parcel (p0 es el Parcel que llega por parámetro)
    override fun writeToParcel(p0: Parcel, p1: Int) {
        p0.writeString(marca)
        p0.writeString(modelo)
        p0.writeInt(anio)
    }

    override fun describeContents(): Int {
        return 0
    }

    // 3. EL CREATOR: Es obligatorio y debe ser un "companion object"
    companion object CREATOR : Parcelable.Creator<Vehiculo2> {
        override fun createFromParcel(parcel: Parcel): Vehiculo2 {
            return Vehiculo2(parcel)
        }

        override fun newArray(size: Int): Array<Vehiculo2?> {
            return arrayOfNulls(size)
        }
    }
}
