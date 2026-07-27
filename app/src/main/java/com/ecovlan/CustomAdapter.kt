package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapter: RecyclerView.Adapter<CustomAdapter.ViewHolder>(){

    val cantidad = arrayOf("5 Kg - Plástico","8 kg - Vidrio","Canje Mostaza","3 kg - Papel","2 kg - Batería","3 kg - Vidrio","3 kg - Papel","2 kg - Batería")
    val fecha = arrayOf("12 de Noviembre","01 de Noviembre","20 de Octubre","08 de Octubre","27 de Septiembre","15 de Septiembre","03 de Septiembre","23 de Agosto")
    val puntos = arrayOf("+15 Puntos","+18 Puntos","-40 Puntos","+8 Puntos","+15 Puntos","+10 Puntos","+8 Puntos","+15 Puntos")

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        var v = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout,viewGroup,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder,i: Int) {
        viewHolder.itemCantidad.text = cantidad[i]
        viewHolder.itemFecha.text = fecha[i]
        viewHolder.itemPuntos.text = puntos[i]
    }

    override fun getItemCount(): Int {
        return cantidad.size
    }

    inner class ViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
        var itemCantidad: TextView
        var itemFecha: TextView
        var itemPuntos: TextView

        init {
            itemCantidad = itemView.findViewById(R.id.txtCantidadReciclada)
            itemFecha = itemView.findViewById(R.id.txtFechaReciclaje)
            itemPuntos = itemView.findViewById(R.id.txtPuntosGanados)
        }
    }
}