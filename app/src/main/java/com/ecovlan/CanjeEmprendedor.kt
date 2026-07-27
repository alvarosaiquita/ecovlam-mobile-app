package com.ecovlan

import android.annotation.SuppressLint
import android.content.ContentValues
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FieldValue
import kotlinx.android.synthetic.main.activity_canje_emprendedor.*
import kotlinx.android.synthetic.main.activity_otorgar_puntos.*
import kotlinx.android.synthetic.main.activity_registro_correo.*
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class CanjeEmprendedor : AppCompatActivity() {

    private var correoEmprendedor: String? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_canje_emprendedor)

        //Obtener datos de Principal Emprendedor al elegir un Canje
        //correoEmprendedor = intent.getStringExtra("correo")
        val canje = intent.getParcelableExtra<Canje>("canje")
        if (canje != null){
            db.collection("Canje").document(canje.codigoCanje).get().addOnSuccessListener {
                valorCodigoCanje.text = it.id
                //valorFechaCanje.text = it.get("fecha_canje") as String
                valorFechaCanje.text = obtenerFecha(it.get("fecha_canje") as Timestamp)
                valorCorreoCanje.text = it.get("id_reciclador") as String

                db.collection("Recompensa").document(it.get("cod_recompensa") as String).get()
                    .addOnSuccessListener { recompensa ->
                    valorDescuentoCanje.text = (recompensa.get("descuento") as Number).toString()+"%" //
                }

                db.collection("Reciclador").document(it.get("id_reciclador") as String).get()
                    .addOnSuccessListener { reciclador ->
                    valorNombreRecicladorCanje.text = reciclador.get("nombre") as String + " " + reciclador.get("apellido") as String
                    valorDNICanje.text = reciclador.get("dni") as String
                }

            }

            alertaAceptarCanje(canje)
            alertaRechazarCanje(canje)
        }

        /*alertaAceptarCanje(canje!!)
        alertaRechazarCanje(canje!!)*/
    }

    private fun obtenerFecha(timestamp: Timestamp):String{
        val milliseconds = timestamp.seconds * 1000 + timestamp.nanoseconds / 1000000
        val sdf = SimpleDateFormat("dd/MM/yyyy")
        val netDate = Date(milliseconds)
        val date = sdf.format(netDate).toString()
        return date
    }

    private fun alertaRechazarCanje(canje: Canje){
        val builder = AlertDialog.Builder(this)
        btnRechazarCanje.setOnClickListener {
            builder.setMessage(
                "¿Desea rechazar el canje?"
            )
            builder.setPositiveButton("Sí") { _, _ ->
                rechazarCanje(canje)
                Toast.makeText(this, "Canje rechazado con éxito", Toast.LENGTH_SHORT).show()
                finish()
            }
            builder.setNegativeButton("No") { _, _ ->
                //Toast.makeText(this, "Operación cancelada", Toast.LENGTH_SHORT).show()
            }
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    private fun rechazarCanje(canje: Canje) {
        db.collection("Canje").document(canje.codigoCanje).update(
            hashMapOf(
                "estado" to "rechazado",
                "fecha_actualizacion_estado" to FieldValue.serverTimestamp()
            )
        )

        //Restaurar puntos al Reciclador
        db.collection("Canje").document(canje.codigoCanje).get().addOnSuccessListener {
            db.collection("Reciclador").document(canje.correoReciclador).update(
                "puntos", FieldValue.increment((it.get("puntos_canjeados") as Number).toDouble())
            )
        }

    }

    private fun alertaAceptarCanje(canje: Canje){
        val builder = AlertDialog.Builder(this)
        btnAceptarCanje.setOnClickListener {
            builder.setMessage(
                "¿Desea aceptar el canje?"
            )
            builder.setPositiveButton("Sí") { _, _ ->
                aceptarCanje(canje)
                Toast.makeText(this, "Canje aceptado con éxito", Toast.LENGTH_SHORT).show()
                finish()
            }
            builder.setNegativeButton("No") { _, _ ->
                //Toast.makeText(this, "Operación cancelada", Toast.LENGTH_SHORT).show()
            }
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    private fun aceptarCanje(canje: Canje) {
        db.collection("Canje").document(canje.codigoCanje).update(
            hashMapOf(
                "estado" to "aceptado",
                "fecha_actualizacion_estado" to FieldValue.serverTimestamp()
            )
        )
    }

}