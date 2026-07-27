package com.ecovlan

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Timestamp
import kotlinx.android.synthetic.main.fragment_principal.*

private const val CORREO = "correo"
private const val PROVEEDOR = "proveedor"

class PrincipalFragment : Fragment() {

    private lateinit var listaPR:ArrayList<Recompensa>
    private lateinit var listaR:ArrayList<Recompensa>
    private var correo: String? = null
    private var proveedor: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            correo = it.getString(CORREO)
            proveedor = it.getString(PROVEEDOR)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View? {

        val view:View = inflater.inflate(com.ecovlan.R.layout.fragment_principal, container, false)
        val recyclerViewRecompensas = view.findViewById<RecyclerView>(com.ecovlan.R.id.recyclerViewRecompensas)
        val recyclerViewProximasRecompensas = view.findViewById<RecyclerView>(com.ecovlan.R.id.recyclerViewProximasRecompensas)
        recyclerViewRecompensas.layoutManager = LinearLayoutManager(activity)
        recyclerViewProximasRecompensas.layoutManager = LinearLayoutManager(activity)

        listaR = ArrayList()
        listaPR = ArrayList()

        db.collection("Reciclador").document(correo!!).get().addOnSuccessListener { reciclador ->
            db.collection("Recompensa").get().addOnSuccessListener { recompensas ->
                val adapterRecompensas = CustomAdapterRecompensas(listaR)
                val adapterProxRecompensas = CAProximasRecompensas(listaPR)
                recyclerViewRecompensas.adapter = adapterRecompensas
                recyclerViewProximasRecompensas.adapter = adapterProxRecompensas
                for (recompensa in recompensas) {
                    db.collection("Emprendedor").document(recompensa.get("id_emprendedor") as String)
                        .get().addOnSuccessListener { emprendedor ->
                            val valorRecompensa = recompensa.get("valor") as Number

                            val puntos = reciclador.get("puntos") as Number
                            txtPuntos.text = puntos.toInt().toString()

                            if(valorRecompensa.toDouble() <= puntos.toDouble()){
                                listaR.add(
                                    Recompensa(
                                        emprendedor.get("nombre_emprendimiento") as String, //Nombre emprendimiento
                                        (recompensa.get("descuento") as Number).toString()+"% Descuento", //Descuento
                                        (recompensa.get("valor") as Number).toInt(), //Valor
                                        emprendedor.id,
                                        recompensa.id,
                                        reciclador.id
                                    )
                                )
                                adapterRecompensas.notifyItemInserted(listaR.size-1)
                            }else{
                                listaPR.add(
                                    Recompensa(
                                        emprendedor.get("nombre_emprendimiento") as String, //Nombre emprendimiento
                                        (recompensa.get("descuento") as Number).toString()+"% Descuento", //Descuento
                                        (recompensa.get("valor") as Number).toInt(), //Valor
                                        emprendedor.id,
                                        recompensa.id,
                                        reciclador.id
                                    )
                                )
                                adapterProxRecompensas.notifyItemInserted(listaPR.size-1)
                            }

                    }
                        .addOnFailureListener { exception ->
                            Log.d(ContentValues.TAG, "Error getting documents: ", exception)
                        }

                }


                //Evento cuando se seleccione un elemento de la lista de recompensas habilitadas
                adapterRecompensas.onItemClick = {
                    val intent = Intent(this.context,CanjeRecompensaReciclador::class.java)
                    intent.putExtra("recompensa",it)
                    startActivity(intent)
                }
            }
                .addOnFailureListener { exception ->
                    Log.d(ContentValues.TAG, "Error getting documents: ", exception)
                }
        }
            .addOnFailureListener { exception ->
                Log.d(ContentValues.TAG, "Error getting documents: ", exception)
            }


        return view
    }

}