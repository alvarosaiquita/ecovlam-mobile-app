package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CAProximasRecompensas(private val listaRecompensas: ArrayList<Recompensa>): RecyclerView.Adapter<CAProximasRecompensas.ProxRecompensaViewHolder>(){

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ProxRecompensaViewHolder {
        var view = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout_proximas_recompensas,viewGroup,false)
        return ProxRecompensaViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ProxRecompensaViewHolder,i: Int) {
        val listaPR = listaRecompensas[i]
        viewHolder.itemNombreEmprendimiento.text = listaPR.nombreEmprendimiento
        viewHolder.itemDescuento.text = listaPR.descuento
        viewHolder.itemPrecio.text = listaPR.precio.toString()
    }

    override fun getItemCount(): Int {
        return listaRecompensas.size
    }

    inner class ProxRecompensaViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
        var itemNombreEmprendimiento: TextView
        var itemDescuento: TextView
        var itemPrecio: TextView

        init {
            itemNombreEmprendimiento = itemView.findViewById(R.id.txtNombreEmprendimiento)
            itemDescuento = itemView.findViewById(R.id.txtDescuento)
            itemPrecio = itemView.findViewById(R.id.txtPrecio)
        }
    }
}