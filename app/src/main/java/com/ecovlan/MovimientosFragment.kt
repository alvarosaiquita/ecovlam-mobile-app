package com.ecovlan

import android.content.ContentValues
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.firebase.Timestamp
import java.nio.channels.Selector
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

private const val CORREO = "correo"
class MovimientosFragment : Fragment() {

    private var correo: String? = null
    private lateinit var listaMovReciclajeCanje:ArrayList<Movimiento>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            correo = it.getString(CORREO)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View? {
        val view:View = inflater.inflate(R.layout.fragment_movimientos, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewF)
        recyclerView.layoutManager = LinearLayoutManager(activity)

        listaMovReciclajeCanje = ArrayList()

        db.collection("Reciclaje").get().addOnSuccessListener { reciclajes ->
            db.collection("Canje").get().addOnSuccessListener { canjes ->
                val adapter = CAMovimientosEncargado(listaMovReciclajeCanje)
                recyclerView.adapter = adapter
                for (reciclaje in reciclajes) {
                    if (reciclaje.get("id_reciclador") as String == correo){
                        listaMovReciclajeCanje.add(
                            Movimiento(
                                obtenerMaterialesReciclados(reciclaje.get("material_cantidad") as HashMap<String, Int>),
                                obtenerFecha(reciclaje.get("fecha") as Timestamp),
                                "+"+(reciclaje.get("puntos") as String)+" Puntos"
                            )
                        )
                        adapter.notifyItemInserted(listaMovReciclajeCanje.size-1)
                    }
                }
                for (canje in canjes) {
                    if (canje.get("id_reciclador") as String == correo){
                        listaMovReciclajeCanje.add(
                            Movimiento(
                                canje.get("cod_recompensa") as String,
                                obtenerFecha(canje.get("fecha_canje") as Timestamp),
                                "-"+(canje.get("puntos_canjeados") as Number).toString()+" Puntos"
                            )
                        )
                        adapter.notifyItemInserted(listaMovReciclajeCanje.size-1)
                    }
                }
            }
        }

        /*db.collection("Reciclaje").get().addOnSuccessListener { reciclajes ->
            val adapter = CAMovimientosEncargado(listaMovReciclajeCanje)
            recyclerView.adapter = adapter
            for (document in reciclajes) {
                if (document.get("id_reciclador") as String == correo){
                    listaMovReciclajeCanje.add(
                        Movimiento(
                            obtenerMaterialesReciclados(document.get("material_cantidad") as HashMap<String, Int>),
                            obtenerFecha(document.get("fecha") as Timestamp),
                            "+"+(document.get("puntos") as String)+" Puntos"
                        )
                    )
                    adapter.notifyItemInserted(listaMovReciclajeCanje.size-1)
                }
            }
            db.collection("Canje").get().addOnSuccessListener { result ->
                for (document2 in result) {
                    if (document2.get("id_reciclador") as String == correo){
                        listaMovReciclajeCanje.add(
                            Movimiento(
                                document2.get("cod_recompensa") as String,
                                obtenerFecha(document2.get("fecha_canje") as Timestamp),
                                "-"+(document2.get("puntos_canjeados") as String)+" Puntos"
                            )
                        )
                        adapter.notifyItemInserted(listaMovReciclajeCanje.size-1)
                    }
                }

            }


        }*/

        /*db.collection("Reciclaje").get().addOnSuccessListener { result ->
            val adapter = CAMovimientosEncargado(listaMovReciclajeCanje)
            recyclerView.adapter = adapter
            for (document in result) {
                if (document.get("id_reciclador") as String == correo){
                    listaMovReciclajeCanje.add(
                        Movimiento(
                            obtenerMaterialesReciclados(document.get("material_cantidad") as HashMap<String, Int>),
                            obtenerFecha(document.get("fecha") as Timestamp),
                            "+"+(document.get("puntos") as String)+" Puntos"
                        )
                    )
                    adapter.notifyItemInserted(listaMovReciclajeCanje.size-1)
                }
            }
        }*/

        /*db.collection("Canje").get().addOnSuccessListener { result ->
            val adapter = CAMovimientosEncargado(listaMovReciclajeCanje)
            recyclerView.adapter = adapter
            for (document in result) {
                if (document.get("id_reciclador") as String == correo){
                    listaMovReciclajeCanje.add(
                        Movimiento(
                            document.get("cod_recompensa") as String,
                            obtenerFecha(document.get("fecha_canje") as Timestamp),
                            "-"+(document.get("puntos_canjeados") as Number)+" Puntos"
                        )
                    )
                    adapter.notifyItemInserted(listaMovReciclajeCanje.size-1)
                }
            }
        }*/


        /*db.collection("Reciclaje").addSnapshotListener { snapshot, firestoreError ->
            if(firestoreError!=null){
                Log.e("Error en firestore: ","${firestoreError.message}")
                return@addSnapshotListener
            }
            for(document in snapshot!!){
                if (document.get("id_reciclador") as String == correo){
                    listaMovReciclajeCanje.add(
                        Movimiento(
                            obtenerMaterialesReciclados(document.get("material_cantidad") as HashMap<String, Int>),
                            obtenerFecha(document.get("fecha") as Timestamp),
                            "+"+(document.get("puntos") as String)+" Puntos"
                        )
                    )
                }
            }
        }*/

        /*db.collection("Canje").addSnapshotListener { snapshot, firestoreError ->
            if (firestoreError != null) {
                Log.e("Error en firestore: ", "${firestoreError.message}")
                return@addSnapshotListener
            }
            for(document in snapshot!!) {
                if (document.get("id_reciclador") as String == correo){
                    listaMovReciclajeCanje.add(
                        Movimiento(
                            document.get("cod_recompensa") as String,
                            obtenerFecha(document.get("fecha_canje") as Timestamp),
                            "-"+(document.get("puntos_canjeados") as String)+" Puntos"
                        )
                    )
                }
            }
            //listaMovReciclajeCanje.sortBy { it.fecha }
            val adapter = CAMovimientosEncargado(listaMovReciclajeCanje)
            recyclerView.adapter = adapter
            }*/




        return view




    }
    private fun obtenerFecha(timestamp: Timestamp):String{
        val milliseconds = timestamp.seconds * 1000 + timestamp.nanoseconds / 1000000
        val sdf = SimpleDateFormat("dd/MM/yyyy - HH:mm:ss")
        val netDate = Date(milliseconds)
        val date = sdf.format(netDate).toString()
        return date
    }

    private fun obtenerMaterialesReciclados(mapMaterial_cantidad:HashMap<String,Int>): String {
        var materiales:String=""
            for(it in mapMaterial_cantidad){
                if(it.value!=0){
                    materiales=materiales+it.key+" "
                }
            }
        return materiales
    }

}
