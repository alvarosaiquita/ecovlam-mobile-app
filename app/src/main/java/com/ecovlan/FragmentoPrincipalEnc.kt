package com.ecovlan

import android.annotation.SuppressLint
import android.content.ContentValues.TAG
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.SearchView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Timestamp
import java.lang.Integer.parseInt
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

private const val CORREO_ENCARGADO = "correo"

class FragmentoPrincipalEnc : Fragment() {

    private lateinit var listaR:ArrayList<Reciclador>
    private lateinit var listaC:ArrayList<Canje>
    private var correo: String? = null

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
        val view: View = inflater.inflate(R.layout.fragmento_principal_enc, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewPrincipalEnc)
        recyclerView.layoutManager = LinearLayoutManager(activity)

        listaR = ArrayList()
        listaC = ArrayList()
        if (correo == "roberto_martinez09@gmail.com"){

            db.collection("Reciclador").get().addOnSuccessListener { result ->
                val adapter = CustomAdapterReciclador(listaR)
                recyclerView.adapter = adapter
                for (document in result) {
                    listaR.add(
                        Reciclador(
                            document.id,
                            document.get("nombre_usuario") as String,
                            parseInt(document.get("dni") as String)
                        )
                    )
                    adapter.notifyItemInserted(listaR.size-1)
                }

                //Funcion cuando se seleccione un elemento de la lista de recicladores
                seleccionarReciclador(adapter)

                //Buscador
                buscador(adapter,view)
            }
                .addOnFailureListener { exception ->
                    Log.d(TAG, "Error getting documents: ", exception)
                }
        }else if (esEmprendedor()){
            listaC = ArrayList()
            db.collection("Canje").get().addOnSuccessListener { result ->
                for (document in result) {
                    val emprendedor = document.get("id_emprendedor") as String
                    if (emprendedor == correo){ //estado = pendiente
                        val estado = document.get("estado") as String
                        if (estado == "pendiente"){
                            listaC.add(
                                Canje(
                                    document.get("id_reciclador") as String,
                                    document.id,
                                    obtenerFecha(document.get("fecha_canje") as Timestamp)
                                )
                            )
                        }
                    }
                }
                val adapter = CustomAdapterCanje(listaC)
                recyclerView.adapter = adapter

                //Funcion cuando se seleccione un elemento de la lista de canjes
                seleccionarCanje(adapter)

                //Buscador
                buscadorCanje(adapter,view)
            }
                .addOnFailureListener { exception ->
                    Log.d(TAG, "Error getting documents: ", exception)
                }
        }

        return view
    }

    private fun obtenerFecha(timestamp: Timestamp):String{
        val milliseconds = timestamp.seconds * 1000 + timestamp.nanoseconds / 1000000
        val sdf = SimpleDateFormat("dd/MM/yyyy")
        val netDate = Date(milliseconds)
        val date = sdf.format(netDate).toString()
        return date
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

    private fun buscadorCanje(adapter:CustomAdapterCanje, view: View){
        var searchView:SearchView = view.findViewById(R.id.searchViewPE)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(p0: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                filterCanje(newText,adapter)
                return false
            }
        })
    }

    private fun seleccionarCanje(adapter:CustomAdapterCanje){
        adapter.onItemClick = {
            val intent = Intent(this.context,CanjeEmprendedor::class.java)
            intent.putExtra("canje",it)
            intent.putExtra(CORREO_ENCARGADO,correo)
            startActivity(intent)
        }
    }

    private fun filterCanje(text: String,adapter:CustomAdapterCanje) {
        // creating a new array list to filter our data.
        val filteredlist = ArrayList<Canje>()
        // running a for loop to compare elements.
        for (item in listaC) {
            // checking if the entered string matched with any item of our recycler view.
            if (item.correoReciclador.toLowerCase().contains(text.lowercase()) ||
                item.codigoCanje.toLowerCase().contains(text.lowercase()) ||
                item.fecha.toLowerCase().contains(text.lowercase())) {
                // if the item is matched we are
                // adding it to our filtered list.
                filteredlist.add(item)
            }
        }
        if (filteredlist.isEmpty()) {
            // if no item is added in filtered list we are
            // displaying a toast message as no data found.
            Toast.makeText(this.context, "Canje no encontrado", Toast.LENGTH_SHORT).show()
        } else {
            // at last we are passing that filtered
            // list to our adapter class.
            adapter.filterList(filteredlist)
        }
    }

    private fun buscador(adapter:CustomAdapterReciclador, view: View){
        var searchView:SearchView = view.findViewById(R.id.searchViewPE)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(p0: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                filter(newText,adapter)
                return false
            }
        })
    }

    private fun seleccionarReciclador(adapter:CustomAdapterReciclador){
        adapter.onItemClick = {
            val intent = Intent(this.context,OtorgarPuntos::class.java)
            intent.putExtra("reciclador",it)
            intent.putExtra(CORREO_ENCARGADO,correo)
            startActivity(intent)
        }
    }

    private fun filter(text: String,adapter:CustomAdapterReciclador) {
        // creating a new array list to filter our data.
        val filteredlist = ArrayList<Reciclador>()
        // running a for loop to compare elements.
        for (item in listaR) {
            // checking if the entered string matched with any item of our recycler view.
            if (item.correo.toLowerCase().contains(text.lowercase()) ||
                item.nombreUsuario.toLowerCase().contains(text.lowercase()) ||
                item.DNI.toString().toLowerCase().contains(text.lowercase())) {
                // if the item is matched we are
                // adding it to our filtered list.
                filteredlist.add(item)
            }
        }
        if (filteredlist.isEmpty()) {
            // if no item is added in filtered list we are
            // displaying a toast message as no data found.
            Toast.makeText(this.context, "Reciclador no encontrado", Toast.LENGTH_SHORT).show()
        } else {
            // at last we are passing that filtered
            // list to our adapter class.
            adapter.filterList(filteredlist)
        }
    }

}
