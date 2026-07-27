package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapterReciclador(private var listaRecicladores: ArrayList<Reciclador>,): RecyclerView.Adapter<CustomAdapterReciclador.RecicladorViewHolder>(){

    var onItemClick : ((Reciclador) -> Unit)? = null

    fun filterList(filterList: ArrayList<Reciclador>) {
        listaRecicladores = filterList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): RecicladorViewHolder {
        var view = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout_encargado_principal,viewGroup,false)
        return RecicladorViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: RecicladorViewHolder,i: Int) {
        val listaR = listaRecicladores[i]
        viewHolder.itemCorreo.text = listaR.correo
        viewHolder.itemNombreUsuario.text = listaR.nombreUsuario
        viewHolder.itemDNI.text = listaR.DNI.toString()

        viewHolder.itemView.setOnClickListener {
            onItemClick?.invoke(listaR)
        }
    }

    override fun getItemCount(): Int {
        return listaRecicladores.size
    }

    inner class RecicladorViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
        var itemCorreo: TextView
        var itemNombreUsuario: TextView
        var itemDNI: TextView

        init {
            itemCorreo = itemView.findViewById(R.id.txtCorreoCL)
            itemNombreUsuario = itemView.findViewById(R.id.txtNombreUsuarioCL)
            itemDNI = itemView.findViewById(R.id.txtDNICL)
        }
    }
}