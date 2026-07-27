package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CAMovimientosEncargado(private val listaRecompensas: ArrayList<Movimiento>):
    RecyclerView.Adapter<CAMovimientosEncargado.ProxRecompensaViewHolder>(){

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ProxRecompensaViewHolder {
        var view = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout,viewGroup,false)
        return ProxRecompensaViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ProxRecompensaViewHolder,i: Int) {
        val listaPR = listaRecompensas[i]
        viewHolder.itemNombreEmprendimiento.text = listaPR.nombreReciclador
        viewHolder.itemDescuento.text = listaPR.fecha
        viewHolder.itemPrecio.text = listaPR.puntos
    }

    override fun getItemCount(): Int {
        return listaRecompensas.size
    }

    inner class ProxRecompensaViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
        var itemNombreEmprendimiento: TextView
        var itemDescuento: TextView
        var itemPrecio: TextView

        init {
            itemNombreEmprendimiento = itemView.findViewById(R.id.txtCantidadReciclada)
            itemDescuento = itemView.findViewById(R.id.txtFechaReciclaje)
            itemPrecio = itemView.findViewById(R.id.txtPuntosGanados)
        }
    }
}