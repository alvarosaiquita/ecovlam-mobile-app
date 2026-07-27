package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CATablaPuntosCabecera(): RecyclerView.Adapter<CATablaPuntosCabecera.RecompensaViewHolder>(){

    val material = arrayOf("Material")
    val cantidad = arrayOf("Cantidad")
    val puntos = arrayOf("Puntos")

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): RecompensaViewHolder {
        var view = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout_tabla_puntos,viewGroup,false)
        return RecompensaViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: RecompensaViewHolder,i: Int) {
        viewHolder.itemMaterial.text = material[i]
        viewHolder.itemCantidad.text = cantidad[i]
        viewHolder.itemPuntos.text = puntos[i]
    }

    override fun getItemCount(): Int {
        return material.size
    }

    inner class RecompensaViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
        var itemMaterial: TextView
        var itemCantidad: TextView
        var itemPuntos: TextView

        init {
            itemMaterial = itemView.findViewById(R.id.txtMaterialCL)
            itemCantidad = itemView.findViewById(R.id.txtCantidadCL)
            itemPuntos = itemView.findViewById(R.id.txtPuntosCL)
        }
    }
}