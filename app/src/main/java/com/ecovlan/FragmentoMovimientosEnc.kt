package com.ecovlan

import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

private const val CORREO_ENCARGADO = "correo"

class FragmentoMovimientosEnc : Fragment() {

    private var correo: String? = null
    private lateinit var listaM:ArrayList<Movimiento>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            correo = it.getString(CORREO_ENCARGADO)
        }

    }

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View? {
        val view:View = inflater.inflate(R.layout.fragmento_movimientos_enc, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewMovEnc)
        recyclerView.layoutManager = LinearLayoutManager(activity)

        if (correo == "roberto_martinez09@gmail.com"){
            listaM = ArrayList()
            db.collection("Reciclaje").get().addOnSuccessListener { result ->
                val adapter = CAMovimientosEncargado(listaM)
                recyclerView.adapter = adapter
                for (document in result) {
                    if (document.get("id_encargado") as String == correo){
                        listaM.add(
                            Movimiento(
                                /*nombreReciclador(document.get("id_reciclador"))*/
                                document.get("id_reciclador") as String,
                                obtenerFecha(document.get("fecha") as Timestamp),
                                "+"+(document.get("puntos") as String)+" Puntos"
                            )
                        )
                        adapter.notifyItemInserted(listaM.size-1)
                    }
                }
            }
                .addOnFailureListener { exception ->
                    Log.d(ContentValues.TAG, "Error getting documents: ", exception)
                }
        }else if (esEmprendedor()){
            listaM = ArrayList()
            db.collection("Canje").get().addOnSuccessListener { result ->
                for (document in result) {
                    if (document.get("id_emprendedor") as String == correo && document.get("estado") as String != "pendiente"){
                        listaM.add(
                            Movimiento(
                                document.get("id_reciclador") as String,
                                obtenerFecha(document.get("fecha_actualizacion_estado") as Timestamp),
                                (document.get("estado") as String).uppercase()
                            )
                        )
                    }

                }
                val adapter = CAMovimientosEncargado(listaM)
                recyclerView.adapter = adapter
            }
                .addOnFailureListener { exception ->
                    Log.d(ContentValues.TAG, "Error getting documents: ", exception)
                }
        }

        return view
    }

    private fun esEmprendedor(): Boolean {
        var esEmprendedor:Boolean = false
        esEmprendedor = (correo == "eriiicarrillo@gmail.com" ||
                correo == "lautaro.agustin2699@gmail.com" ||
                correo == "luisvaldez@gmail.com" ||
                correo == "mateo.fran@gmail.com" ||
                correo == "soleemorenoo@gmail.com")
        return esEmprendedor
    }

    private fun obtenerFecha(timestamp: Timestamp):String{
        val milliseconds = timestamp.seconds * 1000 + timestamp.nanoseconds / 1000000
        val sdf = SimpleDateFormat("dd/MM/yyyy - HH:mm:ss")
        val netDate = Date(milliseconds)
        val date = sdf.format(netDate).toString()
        return date
    }

    /*private fun nombreReciclador(idReciclador:String):String{
        lateinit var nombre:String
        db.collection("Reciclador").document(idReciclador).get().addOnSuccessListener {
            var apellido = it.get("apellido") as String
            var nombre = it.get("nombre") as String
            nombre = "$apellido, $nombre"
        }.addOnFailureListener { exception ->
            Log.d(ContentValues.TAG, "Error getting documents: ", exception)
        }
        return nombre
    }*/

}
