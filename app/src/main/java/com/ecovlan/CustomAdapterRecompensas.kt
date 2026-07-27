package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapterRecompensas(private val listaRecompensas: ArrayList<Recompensa>): RecyclerView.Adapter<CustomAdapterRecompensas.RecompensaViewHolder>(){

    var onItemClick : ((Recompensa) -> Unit)? = null

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): RecompensaViewHolder {
        var view = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout_recompensas,viewGroup,false)
        return RecompensaViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: RecompensaViewHolder,i: Int) {
        val listaR = listaRecompensas[i]
        viewHolder.itemNombreEmprendimiento.text = listaR.nombreEmprendimiento
        viewHolder.itemDescuento.text = listaR.descuento
        viewHolder.itemPrecio.text = listaR.precio.toString()

        viewHolder.itemView.setOnClickListener {
            onItemClick?.invoke(listaR)
        }
    }

    override fun getItemCount(): Int {
        return listaRecompensas.size
    }

    inner class RecompensaViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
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