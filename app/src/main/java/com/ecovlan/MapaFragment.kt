package com.ecovlan

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import kotlinx.android.synthetic.main.fragment_mapa.*

class MapaFragment : Fragment(), OnMapReadyCallback {
    private lateinit var mapa: GoogleMap

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        map_view.onCreate(savedInstanceState)
        map_view.onResume()
        map_view.getMapAsync(this)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_mapa, container, false)
    }
    override fun onMapReady(map: GoogleMap) {
        map?.let {
            mapa=it
        }
        createMarker()
    }
    private fun createMarker() {
        val coordenadas = LatLng(-24.21273528674915, -65.26680225478599)
        val marker =MarkerOptions().position(coordenadas).title("Punto Verde 1 Malvinas")
        mapa.addMarker(marker)
        mapa.animateCamera(
            CameraUpdateFactory.newLatLngZoom(coordenadas,12f),
            2500,
            null
        )
    }

}