package com.example.googlemaps;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import com.example.googlemaps.MapFragment;
import com.example.googlemaps.SpinnerFragment;

public class MainActivity extends AppCompatActivity implements SpinnerFragment.OnProvinciaSelectedListener {

    private SpinnerFragment spinnerFragment;
    private MapFragment mapFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Obtener los fragments
        FragmentManager fragmentManager = getSupportFragmentManager();
        spinnerFragment = (SpinnerFragment) fragmentManager.findFragmentById(R.id.fragmentSpinner);
        mapFragment = (MapFragment) fragmentManager.findFragmentById(R.id.fragmentMap);

        // Configurar listener para comunicación entre fragments
        if (spinnerFragment != null) {
            spinnerFragment.setOnProvinciaSelectedListener(this);
        }
    }

    @Override
    public void onProvinciaSelected(String provincia, com.google.android.gms.maps.model.LatLng coordenadas) {
        // Cuando se selecciona una provincia, agregar marcador en el mapa
        if (mapFragment != null) {
            mapFragment.agregarMarcadorProvincia(provincia, coordenadas);
        }
    }
}