package com.ecovlan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapterTablaPuntos(private val listaReciclaje: MutableList<Reciclaje>/*,
                               private val onClickDelete : ((Int) -> Unit)? = null*/
): RecyclerView.Adapter<CustomAdapterTablaPuntos.RecompensaViewHolder>(){

    var onClickDelete : ((Int) -> Unit)? = null

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): RecompensaViewHolder {
        var view = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout_tabla_puntos,viewGroup,false)
        return RecompensaViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: RecompensaViewHolder,i: Int) {
        val listaR = listaReciclaje[i]
        viewHolder.itemMaterial.text = listaR.material
        viewHolder.itemCantidad.text = listaR.cantidad.toString()
        viewHolder.itemPuntos.text = listaR.puntos.toString()
        viewHolder.itemEliminar.setImageResource(R.drawable.icono_eliminar)

        /*viewHolder.itemView.setOnClickListener {
            onItemClick?.invoke(listaR)
        }*/
        viewHolder.itemEliminar.setOnClickListener{
            onClickDelete?.invoke(i)
        }

    }

    override fun getItemCount(): Int {
        return listaReciclaje.size
    }

    inner class RecompensaViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){

        var itemMaterial: TextView
        var itemCantidad: TextView
        var itemPuntos: TextView
        lateinit var itemEliminar: ImageButton

        init {
            itemMaterial = itemView.findViewById(R.id.txtMaterialCL)
            itemCantidad = itemView.findViewById(R.id.txtCantidadCL)
            itemPuntos = itemView.findViewById(R.id.txtPuntosCL)
            itemEliminar = itemView.findViewById(R.id.ibEliminar)
        }
    }
}