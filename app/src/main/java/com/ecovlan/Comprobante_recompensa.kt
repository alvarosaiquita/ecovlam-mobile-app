package com.ecovlan

import android.annotation.SuppressLint
import android.content.DialogInterface
import android.content.Intent
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.annotation.RequiresApi
import com.ecovlan.databinding.ActivityComprobanteRecompensaBinding
import kotlinx.android.synthetic.main.activity_comprobante_recompensa.btn_GuardarComprobante
import kotlinx.android.synthetic.main.activity_comprobante_recompensa.*
import androidx.appcompat.app.AlertDialog
import java.util.*

class Comprobante_recompensa : AppCompatActivity() {

    lateinit var binding: ActivityComprobanteRecompensaBinding

    @SuppressLint("MissingInflatedId")
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_comprobante_recompensa)

        val binding = ActivityComprobanteRecompensaBinding.inflate(layoutInflater)
                    setContentView(binding.root)
//datos de emprendedor
        db.collection("Emprendedor").document("eriiicarrillo@gmail.com")
            .get()
            .addOnSuccessListener {
                //txtNombreEmprendedor.text=it.get("nombre_emprendimiento") as String()
                    document ->
                if (document != null){
                    txtnombreEmprendimientoRecompensa.text=document.get("nombre_emprendimiento").toString()
                }
            }
            .addOnFailureListener { exeption ->
                binding.txtnombreEmprendimientoRecompensa.text = "No se a podido traer los datos de Emprendedor"
            }
//datos de reciclador
        db.collection("Reciclador").document("mrod.34@hotmail.com")
            .get()
            .addOnSuccessListener {
                    document ->
                if (document != null){
                    txtdatosReciclador.text=document.get("nombre").toString()
                    txtdatosReciclador2.text=document.get("apellido").toString()
                }
            }
            .addOnFailureListener { exeption ->
                binding.txtnombreEmprendimientoRecompensa.text = "No se a podido traer los datos de Reciclador"
            }

        //datos de recpmpensa
        db.collection("Recompensa").document("recompensa2")
            .get()
            .addOnSuccessListener {
                    document ->
                if (document != null){
                    txtdatosRecompensa.text=document.get("descuento").toString()
                }
            }
            .addOnFailureListener { exeption ->
                binding.txtdatosRecompensa.text = "No se a podido traer los datos de Reciclador"
            }

        btn_GuardarComprobante.setOnClickListener {
            AlertDialog.Builder(this).apply {
                //setTitle("¿Confirma el canje?")
                setMessage("Se genero con exito el comprobante de canje. Desea Continuar?")
                setPositiveButton("Si") { _: DialogInterface, _: Int ->
                    val actPrincipal: Intent =
                        Intent(applicationContext, PrincipalFragment::class.java)
                    //actualizar los puntos del reciclador restando sus puntos con los puntos de valor de una recompensa
                    //del emprendimiento seleccionado
                    startActivity(actPrincipal)
                    // startActivity(new Intent(CanjeRecompensaReciclador.this, activity_comprobante_recompensa.class))
                }
                setNegativeButton("No", null)
            }.show()
        }
        //fecha actual
        //vt = txtFechaCanjeActual
        //val mDialogView = LayoutInflater.from(this).inflate(R.layout.activity_comprobante_recompensa, null)
        //val datetime = LocalDateTime.now()
        /*val fecha_actual: TextView = findViewById(R.id.txtFechaCanjeActual) as TextView
        val c: Calendar = Calendar.getInstance()
        var anio: Int = c.get(Calendar.YEAR) //obtenemos el año
        var mes: Int = c.get(Calendar.MONTH) //obtenemos el mes
        var dia: Int = c.get(Calendar.DAY_OF_MONTH) // obtemos el día.
        fecha_actual.setText(dia ,mes, anio)
        txtFechaCanjeActual.text=fecha_actual.toString()*/




    }

}
/*private fun TextView.setText(dia: Int, mes: Int, anio: Int) {
    val c: Calendar = Calendar.getInstance()
    var anio: Int = c.get(Calendar.YEAR) //obtenemos el año
    var mes: Int = c.get(Calendar.MONTH) //obtenemos el mes
    var dia: Int = c.get(Calendar.DAY_OF_MONTH) // obtemos el día.
}*/
