package com.ecovlan

import android.annotation.SuppressLint
import android.content.ContentValues.TAG
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FieldValue
import kotlinx.android.synthetic.main.activity_otorgar_puntos.*
import java.util.*
import kotlin.collections.ArrayList

private const val CORREO_ENCARGADO = "correo"
private const val cantidadEstandarPlastico = 1000
private const val puntosEstandarPlastico = 25
private const val cantidadEstandarPapel = 1000
private const val puntosEstandarPapel = 5
private const val cantidadEstandarVidrio = 1000
private const val puntosEstandarVidrio = 10
private const val cantidadEstandarMetal = 1000
private const val puntosEstandarMetal = 15
private const val cantidadEstandarBateria = 1000
private const val puntosEstandarBateria = 20
private const val capacidadTotalPlastico = 50000
private const val capacidadTotalPapel = 50000
private const val capacidadTotalVidrio = 50000
private const val capacidadTotalMetal = 50000
private const val capacidadTotalBateria = 50000

class OtorgarPuntos : AppCompatActivity(), AdapterView.OnItemClickListener {
    private lateinit var listaR:MutableList<Reciclaje>
    private lateinit var listaT:MutableList<Total>
    private var correoEncargado: String? = null
    private var correoReciclador: String? = null
    private var puntos: Int? = null

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_otorgar_puntos)

        //Combobox
        ddmMaterial.onItemClickListener = this@OtorgarPuntos
        ddmMaterial.hint = "Plástico"

        //Obtener datos de Principal Encargado al elegir un Reciclador
        correoEncargado = intent.getStringExtra(CORREO_ENCARGADO)
        val reciclador = intent.getParcelableExtra<Reciclador>("reciclador")
        if (reciclador != null){
            db.collection("Reciclador").document(reciclador.correo).get().addOnSuccessListener {
                valorNombre.text = it.get("nombre") as String
                valorApellido.text = it.get("apellido") as String
                valorCorreo.text = it.id
                valorDNI.text = it.get("dni") as String
                valorTelefono.text = it.get("telefono") as String
                valorBarrio.text = it.get("barrio") as String
            }
        }

        //Tabla puntos
        //Tabla puntos: Cabecera
        val recyclerViewCabecera = findViewById<RecyclerView>(R.id.recyclerViewTablaPuntosCabecera)
        recyclerViewCabecera.layoutManager = LinearLayoutManager(this)
        val adapterCabecera = CATablaPuntosCabecera()
        recyclerViewCabecera.adapter = adapterCabecera

        //Tabla puntos: Reciclajes
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewTablaPuntos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        listaR = ArrayList()
        /*listaR.add(Reciclaje("Plástico",2,12))
        listaR.add(Reciclaje("Plástico",2,12))
        listaR.add(Reciclaje("Vidrio",5,10))
        listaR.add(Reciclaje("Metal",3,15))
        listaR.add(Reciclaje("Papel",2,13))
        listaR.add(Reciclaje("Otro",7,10))*/

        val adapter = CustomAdapterTablaPuntos(listaR)
        recyclerView.adapter = adapter

        //Tabla puntos: Total
        val recyclerViewTotal = findViewById<RecyclerView>(R.id.recyclerViewTablaPuntosTotal)
        recyclerViewTotal.layoutManager = LinearLayoutManager(this)

        listaT = ArrayList()
        //listaT.add(Total(" ",null,null))
        listaT.add(Total("TOTAL",totalCantidad(),totalPuntos()))

        val adapterTotal = CATablaPuntosTotal(listaT)
        recyclerViewTotal.adapter = adapterTotal

        aniadirMaterial(adapter,recyclerViewTotal)
        eliminarMaterial(adapter,recyclerViewTotal)
        alertaRegistrarCanje()
        cambioTexto()
        //setTable()
    }

    private fun alertaRegistrarCanje(){
        val builder = AlertDialog.Builder(this)
        puntos = listaT[0].puntos
        btnRegistrarReciclaje.setOnClickListener {
            if (puntos != 0) {
                builder.setMessage(
                    "¿Desea registrar el Reciclaje y otorgar $puntos puntos a " + valorNombre.text +
                            " " + valorApellido.text+"?"
                )
                builder.setPositiveButton("Sí") { _, it ->
                    //Toast.makeText(this, "Respuesta SI", Toast.LENGTH_SHORT).show()
                    registrarCanje()
                    Toast.makeText(this, "Reciclaje registrado con éxito", Toast.LENGTH_SHORT).show()
                    finish()
                }
                builder.setNegativeButton("No") { _, it ->
                    Toast.makeText(this, "Operación cancelada", Toast.LENGTH_SHORT).show()
                }
                val dialog: AlertDialog = builder.create()
                dialog.show()
            }else{
                Toast.makeText(this, "Debe añadir materiales a reciclar para sumar puntos",
                Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun registrarCanje(){
        //Registrar Reciclaje
        val listaCantidadTotalMateriales:ArrayList<Int> = cantidadTotalMateriales()
        correoReciclador = valorCorreo.text.toString()
        val docReciclaje = hashMapOf(
            "fecha" to Timestamp(Date()), //FieldValue.serverTimestamp()
            "id_encargado" to correoEncargado.toString(),
            "id_reciclador" to correoReciclador.toString(),
            "puntos" to listaT[0].puntos.toString(),
            "material_cantidad" to hashMapOf(
                "plastico" to listaCantidadTotalMateriales[0],
                "papel" to listaCantidadTotalMateriales[1],
                "metal" to listaCantidadTotalMateriales[2],
                "vidrio" to listaCantidadTotalMateriales[3],
                "bateria" to listaCantidadTotalMateriales[4]
            )
        )

        db.collection("Reciclaje")
            .add(docReciclaje)
            .addOnSuccessListener { documentReference ->
                Log.d(TAG, "DocumentSnapshot written with ID: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Error adding document", e)
            }

        //Actualizar puntos en el Reciclador
        db.collection("Reciclador").document(correoReciclador!!).update(
            "puntos", FieldValue.increment(listaT[0].puntos.toDouble())
        )

        //Actualizar Contenedores
        //Porcentaje a decrementar
        val porcentajeDecrementarPlastico = listaCantidadTotalMateriales[0]*100/ capacidadTotalPlastico
        val porcentajeDecrementarPapel = listaCantidadTotalMateriales[1]*100/ capacidadTotalPapel
        val porcentajeDecrementarMetal = listaCantidadTotalMateriales[2]*100/ capacidadTotalMetal
        val porcentajeDecrementarVidrio = listaCantidadTotalMateriales[3]*100/ capacidadTotalVidrio
        val porcentajeDecrementarBateria = listaCantidadTotalMateriales[4]*100/ capacidadTotalBateria


        db.collection("Encargado").document(correoEncargado!!).get().addOnSuccessListener {
            db.collection("Punto Verde").document(it.get("cod_punto_verde") as String).update(
                mapOf(
                    "contenedor.plastico" to FieldValue.increment(-porcentajeDecrementarPlastico.toDouble()),
                    "contenedor.papel" to FieldValue.increment(-porcentajeDecrementarPapel.toDouble()),
                    "contenedor.metal" to FieldValue.increment(-porcentajeDecrementarMetal.toDouble()),
                    "contenedor.vidrio" to FieldValue.increment(-porcentajeDecrementarVidrio.toDouble()),
                    "contenedor.bateria" to FieldValue.increment(-porcentajeDecrementarBateria.toDouble())
                )
            )
        }
    }

    private fun cantidadTotalMateriales():ArrayList<Int>{
        var lista:ArrayList<Int> = arrayListOf(0,0,0,0,0)
        for (reciclaje in listaR){
            when(reciclaje.material){
                "Plástico" -> {
                    lista[0] += reciclaje.cantidad
                    true
                }
                "Papel" -> {
                    lista[1] += reciclaje.cantidad
                    true
                }
                "Metal" -> {
                    lista[2] += reciclaje.cantidad
                    true
                }
                "Vidrio" -> {
                    lista[3] += reciclaje.cantidad
                    true
                }
                "Batería" -> {
                    lista[4] += reciclaje.cantidad
                    true
                }
                else -> false
            }
        }
        return lista
    }

    private fun eliminarMaterial(adapter:CustomAdapterTablaPuntos,recyclerViewTotal:RecyclerView){
        val builder = AlertDialog.Builder(this)
        adapter.onClickDelete = {
            var reciclaje:Reciclaje = listaR[it]
            var material = reciclaje.material
            var cantidad = reciclaje.cantidad
            var puntos = reciclaje.puntos
            val position = it
            builder.setMessage(
                "¿Desea eliminar el Reciclaje: \n"+
                        "Material: $material \n"+
                        "Cantidad: $cantidad gr\n"+
                        "Puntos: $puntos?\n"
            )
            builder.setPositiveButton("Sí") { _, _ ->
                listaR.removeAt(position)
                adapter.notifyDataSetChanged()

                listaT.set(0,Total("TOTAL",totalCantidad(),totalPuntos()))
                puntos = listaT[0].puntos

                var adapterTotal = CATablaPuntosTotal(listaT)
                recyclerViewTotal.adapter = adapterTotal
            }
            builder.setNegativeButton("No") { _, _ ->
                Toast.makeText(this, "Operación cancelada", Toast.LENGTH_SHORT).show()
            }
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    private fun aniadirMaterial(adapter:CustomAdapterTablaPuntos,recyclerViewTotal:RecyclerView) {
        btnAniadir.setOnClickListener{
            if (validarCantidad()){
                var material = ddmMaterial.text.toString()
                var cantidad = Integer.parseInt(tietCantidad.text.toString())
                listaR.add(Reciclaje(material,cantidad,calcularPuntos(material,cantidad)))
                adapter.notifyItemInserted(listaR.size-1)

                listaT.set(0,Total("TOTAL",totalCantidad(),totalPuntos()))
                puntos = listaT[0].puntos

                var adapterTotal = CATablaPuntosTotal(listaT)
                recyclerViewTotal.adapter = adapterTotal

                tietCantidad.setText("")
            }/*else{
                Toast.makeText(this,"Debe ingresar una cantidad",Toast.LENGTH_SHORT).show()
            }*/
        }
    }

    private fun calcularPuntos(material:String,cantidad:Int):Int{
        var puntosParciales = 0
        when(material){
            "Plástico" -> {
                puntosParciales = Math.round((cantidad* puntosEstandarPlastico/ cantidadEstandarPlastico).toDouble())
                    .toInt()
                true
            }
            "Papel" -> {
                puntosParciales = Math.round((cantidad* puntosEstandarPapel/ cantidadEstandarPapel).toDouble())
                    .toInt()
                true
            }
            "Vidrio" -> {
                puntosParciales = Math.round((cantidad* puntosEstandarVidrio/ cantidadEstandarVidrio).toDouble())
                    .toInt()
                true
            }
            "Metal" -> {
                puntosParciales = Math.round((cantidad* puntosEstandarMetal/ cantidadEstandarMetal).toDouble())
                    .toInt()
                true
            }
            "Batería" -> {
                puntosParciales = Math.round((cantidad* puntosEstandarBateria/ cantidadEstandarBateria).toDouble())
                    .toInt()
                true
            }
            else -> false
        }

        return puntosParciales
    }

    private fun validarCantidad():Boolean{
        var cantidadValida:Boolean = true
        if (tietCantidad.text.toString().isEmpty()){
            txtinCantidad.error = "  "
            Toast.makeText(this,"Debe ingresar una cantidad",Toast.LENGTH_SHORT).show()
            cantidadValida = false
        }else if (Integer.parseInt(tietCantidad.text.toString()) > 1000000){
            txtinCantidad.error = "  "
            Toast.makeText(this,"Debe ingresar una cantidad válida",Toast.LENGTH_SHORT).show()
            cantidadValida = false
        }
        return cantidadValida
    }

    private fun totalCantidad(): Int {
        var totalCantidad:Int = 0
        for (reciclaje in listaR) {
            totalCantidad += reciclaje.cantidad
        }
        return totalCantidad
    }

    private fun totalPuntos(): Int {
        var totalPuntos:Int = 0
        for (reciclaje in listaR) {
            totalPuntos += reciclaje.puntos
        }
        return totalPuntos
    }

    override fun onItemClick(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        val item = parent?.getItemAtPosition(position).toString()

    }

    private fun cambioTexto() {
        tietCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun afterTextChanged(p0: Editable?) {
                txtinCantidad.isErrorEnabled = false
            }
        })
    }
}