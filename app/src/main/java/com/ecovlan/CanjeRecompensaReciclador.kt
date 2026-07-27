package com.ecovlan

import android.content.ContentValues
import android.content.DialogInterface
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FieldValue
import kotlinx.android.synthetic.main.activity_canje_recompensa_reciclador.*
import java.util.*

class CanjeRecompensaReciclador : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_canje_recompensa_reciclador)

        val recompensa = intent.getParcelableExtra<Recompensa>("recompensa")
        if (recompensa != null) {
            vlEmprendimiento.text = recompensa.nombreEmprendimiento
            vlDescuento.text = recompensa.descuento
            vlValor.text = recompensa.precio.toString()

            db.collection("Emprendedor").document(recompensa.idEmprendedor).get().addOnSuccessListener { emprendedor ->
                val duenio = emprendedor.get("nombre") as String + " " + emprendedor.get("apellido") as String
                val direccion = emprendedor.get("calle") as String + " " + (emprendedor.get("numero") as Number).toString() + " " +
                        emprendedor.get("barrio") as String + ", " + emprendedor.get("localidad") as String
                val telefono = (emprendedor.get("telefono") as Number).toString()

                vlDuenio.text = duenio
                vlDireccion.text = direccion
                vlTelefono.text = telefono
            }
                .addOnFailureListener { exception ->
                    Log.d(ContentValues.TAG, "Error getting documents: ", exception)
                }

        }

        alertaCanjearRecompensa(recompensa!!)
    }

    private fun alertaCanjearRecompensa(recompensa: Recompensa) {
        val builder = AlertDialog.Builder(this)
        val precio = recompensa.precio
        btnCanjearRecompensa.setOnClickListener {
            builder.setMessage(
                "¿Desea canjear esta recompensa por $precio puntos?"
            )
            builder.setPositiveButton("Sí") { _, _ ->
                canjearRecompensa(recompensa)
                Toast.makeText(this, "Recompensa canjeada con éxito", Toast.LENGTH_SHORT).show()
                finish()
            }
            builder.setNegativeButton("No") { _, _ ->
                //Toast.makeText(this, "Operación cancelada", Toast.LENGTH_SHORT).show()
            }
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    private fun canjearRecompensa(recompensa: Recompensa) {
        val docCanje = hashMapOf(
            "cod_recompensa" to recompensa.idRecompensa,
            "estado" to "pendiente",
            "fecha_canje" to FieldValue.serverTimestamp(), //Timestamp(Date())
            "id_emprendedor" to recompensa.idEmprendedor,
            "id_reciclador" to recompensa.idReciclador,
            "puntos_canjeados" to recompensa.precio ////////////
        )

        db.collection("Canje")
            .add(docCanje)
            .addOnSuccessListener { documentReference ->
                Log.d(ContentValues.TAG, "DocumentSnapshot written with ID: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.w(ContentValues.TAG, "Error adding document", e)
            }

        //Actualizar puntos en el Reciclador
        db.collection("Reciclador").document(recompensa.idReciclador).update(
            "puntos", FieldValue.increment(-recompensa.precio.toDouble())
        )
    }

}