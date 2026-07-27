package com.ecovlan

import android.Manifest
import android.annotation.SuppressLint
import android.app.appsearch.AppSearchResult
import android.content.ContentValues.TAG
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.GnssAntennaInfo
import android.location.GnssAntennaInfo.Listener
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageButton
import android.widget.PopupWindow
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.get
import androidx.fragment.app.Fragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.FirebaseApp
import com.google.firebase.database.*
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_mapa.*
import kotlinx.android.synthetic.main.activity_principal.*
import kotlinx.android.synthetic.main.fragment_mapa.*
import kotlinx.android.synthetic.main.popup_marker.*
import kotlinx.coroutines.newFixedThreadPoolContext
import java.util.*
import kotlin.collections.HashMap



private const val CORREO = "correo"
private const val PROVEEDOR = "proveedor"

class Mapa : AppCompatActivity(), OnMapReadyCallback,GoogleMap.OnMarkerClickListener{
 // variables globales
    private val db=FirebaseFirestore.getInstance()
    private lateinit var mapa:GoogleMap
    val fragmentoPrincipal = PrincipalFragment()
    val fragmentoMovimientos = MovimientosFragment()
    val fragmentoPerfil = PerfilFragment()
     companion object {
        const val REQUEST_CODE_LOCATION = 0
    }
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() //Quita la barra de acción
        this.getWindow().setBackgroundDrawableResource(R.drawable.color_degradado1) //Color degradado a la barra de estado
        setContentView(R.layout.activity_mapa)

        //Atrapando los datos enviados desde Principal.kt
        val bundle:Bundle? = intent.extras
        val email:String? = bundle?.getString("email")
        val provider:String? = bundle?.getString("provider")


        //Guardado de datos luego de cerrar app
        val prefs: SharedPreferences.Editor = getSharedPreferences(getString(R.string.prefs_file),
            Context.MODE_PRIVATE).edit()
        prefs.putString(CORREO,email)
        prefs.putString(PROVEEDOR,provider)
        prefs.apply()

        navegacion(email,provider)

        //inicia la vista del mapa
        mapa_view2.onCreate(savedInstanceState)
        mapa_view2.onResume()
        mapa_view2.getMapAsync(this)
    }

    private fun navegacion (email:String?,provider:String?){
        val ventanaMapa: Intent = Intent(applicationContext, Mapa::class.java)

        //Envio del email y el proveedor al fragmento perfil reciclador
        val bundle = Bundle()
        bundle.putString(CORREO,email)
        bundle.putString(PROVEEDOR,provider)
        fragmentoPerfil.arguments = bundle
        fragmentoPrincipal.arguments=bundle
        val bundleMov = Bundle()
        bundleMov.putString(CORREO,email)
        fragmentoMovimientos.arguments=bundleMov

        bottomNavigationView2.setOnItemSelectedListener {
            when(it.itemId){
                R.id.principal2-> {
                    setCurrentFragment(fragmentoPrincipal,"")
                    true
                }
                R.id.mapa2 -> {
                    val mapaIntent:Intent = Intent(this,Mapa::class.java).apply {
                        putExtra("email",email)
                        putExtra("provider",provider)}
                    startActivity(mapaIntent)
                    var txtSeccionmapa:TextView = findViewById(R.id.txtSeccionmapa)
                    txtSeccionmapa.setText("Puntos Verdes")
                    true

                }
                R.id.movimientos2 -> {
                    setCurrentFragment(fragmentoMovimientos,"Movimientos")
                    true
                }
                R.id.perfil2 -> {
                    setCurrentFragment(fragmentoPerfil,"Perfil")
                    true
                }
                else -> false
            }
        }
    }

    private fun setCurrentFragment(fragment: Fragment,titulo: String){
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frameLayoutmap2,fragment)
            var txtSeccionMapa:TextView = findViewById(R.id.txtSeccionmapa)
            txtSeccionMapa.setText(titulo)
            commit()
        }
    }
    //inicia el mapa como tal
    override fun onMapReady(googleMap: GoogleMap) {
        mapa=googleMap
        UbicarEnSSdeJujuy()
        mostrarPuntoVerdeEnTiempoReal()
        enableMyLocation()
        mapa.setOnMarkerClickListener(this)
    }

    private fun mostrarPuntoVerdeEnTiempoReal(){
        var ubicacion:HashMap<String,Double>
        db.collection("Punto Verde").addSnapshotListener { snapshot, firestoreError ->
            if(firestoreError!=null){
                Log.e("Error en firestore: ","${firestoreError.message}")
                return@addSnapshotListener
            }
            for(documento in snapshot!!){
                ubicacion= documento.get("ubicacion") as HashMap<String, Double>
                mapa.addMarker(MarkerOptions().position(LatLng(ubicacion.get("latitud")!!,ubicacion.get("longitud")!!)).title(
                    documento.get("titulo") as String?))
            }
        }
    }

    //Click en cualquier Marcador
    override fun onMarkerClick(p0: Marker): Boolean {
        ventanaInfoMarker(p0)
    return false
    }

    //Funcion que hace aparecer la ventana de info cuando hacen click en un marcador
    private fun ventanaInfoMarker(marcador:Marker){
        val popUpView:View = LayoutInflater.from(this).inflate(R.layout.popup_marker,null,false)
        val popUpMarker:PopupWindow= PopupWindow(popUpView,txtComodin.width,txtComodin.height,false)
        llenarpopUpInfo(marcador,popUpView)
        popUpMarker.showAsDropDown(txtComodin2,0,0,Gravity.CENTER)
        popUpView.setOnClickListener(View.OnClickListener {
            popUpMarker.dismiss()
        })
    }

    private fun llenarpopUpInfo(marcador:Marker, popview:View) {
        var txttituloV=popview.findViewById<TextView>(R.id.txt_InfoTitulo)
        var txthorarioV=popview.findViewById<TextView>(R.id.txtHora)
        var txtdiaV=popview.findViewById<TextView>(R.id.txtDias)
        var txtDireccion=popview.findViewById<TextView>(R.id.txtDireccion)
        var txtCapacidadPlastico=popview.findViewById<TextView>(R.id.txtPorcentaje_platico)
        var txtCapacidadPapel=popview.findViewById<TextView>(R.id.txtPorcentaje_papel)
        var txtCapacidadVidrio=popview.findViewById<TextView>(R.id.txtPorcentaje_vidrio)
        var txtCapacidadMetal=popview.findViewById<TextView>(R.id.txtPorcentaje_metal)
        var txtCapacidadBateria=popview.findViewById<TextView>(R.id.txtPorcentaje_bateria)
        var contenedor:HashMap<String,Double>

        db.collection("Punto Verde").get().addOnSuccessListener { resultado ->
            for (documento in resultado) {
                if (marcador.title ==documento.get("titulo")){
                    txttituloV.setText(documento.get("titulo") as String)
                    txthorarioV.setText(documento.get("horario") as String)
                    txtdiaV.setText(documento.get("dia") as String)
                    txtDireccion.setText(obtenerDireccion(marcador.position))
                    contenedor=documento.get("contenedor") as HashMap<String,Double>
                    txtCapacidadPlastico.setText(contenedor.get("plastico").toString()+"%")
                    txtCapacidadPapel.setText(contenedor.get("papel").toString()+"%")
                    txtCapacidadVidrio.setText(contenedor.get("vidrio").toString()+"%")
                    txtCapacidadMetal.setText(contenedor.get("metal").toString()+"%")
                    txtCapacidadBateria.setText(contenedor.get("bateria").toString()+"%")
                }
            }
        }
    }

    private fun obtenerDireccion(position: LatLng): String {
        var geocoder:Geocoder
        var direcciones:List<Address>
        var direccion:String=""
        geocoder= Geocoder(this, Locale.getDefault())
        try {
            direcciones=geocoder.getFromLocation(position.latitude,position.longitude,1)
            direccion=direcciones.get(0).getAddressLine(0)
        }catch (e:Exception){
            e.stackTrace
        }
        return direccion
    }

    //Posicionar el inicio del mapa en S.S. de Jujuy
    private fun UbicarEnSSdeJujuy(){
        val CoordenadasPlazaInmigrantes = LatLng(-24.192047, -65.294479)
        mapa.animateCamera(CameraUpdateFactory.newLatLngZoom(CoordenadasPlazaInmigrantes,12f),
            2500,
            null)
    }

    //***************************** INICIO SOLICITUD DE PERMISOS ***********************************************//
    private fun isPermissionsGranted() = ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED

    @SuppressLint("MissingPermission")
    private fun enableMyLocation() {
        if (!::mapa.isInitialized) return
        if (isPermissionsGranted()) {
            mapa.isMyLocationEnabled = true
        } else {
            requestLocationPermission()
        }
    }
    private fun requestLocationPermission() {
        if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                Manifest.permission.ACCESS_FINE_LOCATION)) {
            Toast.makeText(this, "Ve a ajustes y acepta los permisos", Toast.LENGTH_SHORT).show()
        } else {
            ActivityCompat.requestPermissions(this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                REQUEST_CODE_LOCATION)
        }
    }
    @SuppressLint("MissingPermission")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when(requestCode){
            REQUEST_CODE_LOCATION -> if(grantResults.isNotEmpty() && grantResults[0]==PackageManager.PERMISSION_GRANTED){
                mapa.isMyLocationEnabled = true
            }else{
                Toast.makeText(this, "Para activar la localización ve a ajustes y acepta los permisos", Toast.LENGTH_SHORT).show()
            }
            else -> {}
        }
    }
    @SuppressLint("MissingPermission")
    override fun onResumeFragments() {
        super.onResumeFragments()
        if (!::mapa.isInitialized) return
        if(!isPermissionsGranted()){
            mapa.isMyLocationEnabled = false
            Toast.makeText(this, "Para activar la localización ve a ajustes y acepta los permisos", Toast.LENGTH_SHORT).show()
        }
    }



    //***************************** FIN SOLICITUD DE PERMISOS ***********************************************//

}




















