package com.example.googlemaps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment implements OnMapReadyCallback {
    private GoogleMap myMap;
    private List<Marker> marcadoresProvincias;
    private List<LatLng> coordenadasProvincias;
    private Polygon poligonoActual;
    private Button btnTrazarPoligono;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        marcadoresProvincias = new ArrayList<>();
        coordenadasProvincias = new ArrayList<>();
        btnTrazarPoligono = view.findViewById(R.id.btnTrazarPoligono);

        // Configurar SupportMapFragment
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Configurar botón para trazar polígono
        btnTrazarPoligono.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                trazarPoligono();
            }
        });

        return view;
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        myMap = googleMap;
        LatLng scz = new LatLng(-17.778895255637625, -63.1606723916897);

        // Habilitar controles de zoom
        myMap.getUiSettings().setZoomControlsEnabled(true);
        myMap.getUiSettings().setZoomGesturesEnabled(true);
        myMap.getUiSettings().setScrollGesturesEnabled(true);
        myMap.getUiSettings().setMapToolbarEnabled(true);

        // Configurar estilo del mapa
        myMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);

        // Mover cámara a Santa Cruz con zoom adecuado para ver toda la región
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(scz, 8f));
    }

    public void agregarMarcadorProvincia(String provincia, LatLng coordenadas) {
        if (myMap != null) {
            Marker marker = myMap.addMarker(new MarkerOptions()
                    .position(coordenadas)
                    .title(provincia)
                    .snippet("Capital de la provincia")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
                    .anchor(0.5f, 1.0f));
            
            marcadoresProvincias.add(marker);
            coordenadasProvincias.add(coordenadas);

            // Mover cámara al nuevo marcador con animación suave
            myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(coordenadas, 10f));

            // Habilitar botón si hay al menos 3 marcadores
            if (marcadoresProvincias.size() >= 3) {
                btnTrazarPoligono.setEnabled(true);
                btnTrazarPoligono.setAlpha(1.0f);
            }
        }
    }

    private void trazarPoligono() {
        if (myMap != null && coordenadasProvincias.size() >= 3) {
            // Eliminar polígono anterior si existe
            if (poligonoActual != null) {
                poligonoActual.remove();
            }

            // Crear nuevo polígono conectando los puntos de las provincias seleccionadas
            PolygonOptions polygonOptions = new PolygonOptions()
                    .addAll(coordenadasProvincias)
                    .strokeColor(0xFF1976D2)  // Azul primario profesional
                    .fillColor(0x661976D2)    // Azul semi-transparente más visible
                    .strokeWidth(5);          // Grosor de línea profesional

            poligonoActual = myMap.addPolygon(polygonOptions);
            
            // Ajustar cámara para mostrar todo el polígono
            if (!coordenadasProvincias.isEmpty()) {
                ajustarCamaraAPoligono();
            }
        }
    }

    private void ajustarCamaraAPoligono() {
        if (coordenadasProvincias.isEmpty()) return;

        double minLat = coordenadasProvincias.get(0).latitude;
        double maxLat = coordenadasProvincias.get(0).latitude;
        double minLng = coordenadasProvincias.get(0).longitude;
        double maxLng = coordenadasProvincias.get(0).longitude;

        for (LatLng punto : coordenadasProvincias) {
            if (punto.latitude < minLat) minLat = punto.latitude;
            if (punto.latitude > maxLat) maxLat = punto.latitude;
            if (punto.longitude < minLng) minLng = punto.longitude;
            if (punto.longitude > maxLng) maxLng = punto.longitude;
        }

        LatLng centro = new LatLng((minLat + maxLat) / 2, (minLng + maxLng) / 2);
        myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(centro, 8f));
    }
}

