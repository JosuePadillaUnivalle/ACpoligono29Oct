package com.example.googlemaps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.model.LatLng;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpinnerFragment extends Fragment {
    private Spinner spinnerProvincias;
    private ArrayAdapter<String> adapterProvincias;
    private List<String> listaProvincias;
    private Map<String, LatLng> mapaProvincias;
    private OnProvinciaSelectedListener listener;
    private boolean isSpinnerInitialized = false;

    // Interface para comunicación con el fragment padre
    public interface OnProvinciaSelectedListener {
        void onProvinciaSelected(String provincia, LatLng coordenadas);
    }

    public void setOnProvinciaSelectedListener(OnProvinciaSelectedListener listener) {
        this.listener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_spinner, container, false);

        spinnerProvincias = view.findViewById(R.id.spinnerProvincias);
        inicializarProvincias();

        // Configurar spinner con layout personalizado
        adapterProvincias = new ArrayAdapter<>(requireContext(), R.layout.spinner_item, listaProvincias);
        adapterProvincias.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerProvincias.setAdapter(adapterProvincias);

        // Configurar listener del spinner
        spinnerProvincias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (isSpinnerInitialized && position > 0 && position < listaProvincias.size()) {
                    String provinciaSeleccionada = listaProvincias.get(position);
                    LatLng coordenadas = mapaProvincias.get(provinciaSeleccionada);
                    
                    if (listener != null && coordenadas != null) {
                        listener.onProvinciaSelected(provinciaSeleccionada, coordenadas);
                    }
                    
                    removerProvinciaDelSpinner(provinciaSeleccionada);
                    spinnerProvincias.setSelection(0);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No hacer nada
            }
        });

        // Marcar spinner como inicializado
        spinnerProvincias.post(() -> isSpinnerInitialized = true);

        return view;
    }

    private void inicializarProvincias() {
        mapaProvincias = new HashMap<>();
        listaProvincias = new ArrayList<>();

        // Agregar placeholder inicial
        listaProvincias.add("Seleccione una provincia");

        // Agregar las 15 provincias de Santa Cruz con sus coordenadas (capitales)
        mapaProvincias.put("Andrés Ibáñez", new LatLng(-17.8146, -63.1561)); // Santa Cruz de la Sierra
        listaProvincias.add("Andrés Ibáñez");

        mapaProvincias.put("Ángel Sandoval", new LatLng(-16.9789, -58.9803)); // San Matías
        listaProvincias.add("Ángel Sandoval");

        mapaProvincias.put("Chiquitos", new LatLng(-18.9711, -57.8014)); // San José de Chiquitos
        listaProvincias.add("Chiquitos");

        mapaProvincias.put("Cordillera", new LatLng(-18.3333, -59.75)); // Lagunillas
        listaProvincias.add("Cordillera");

        mapaProvincias.put("Florida", new LatLng(-18.2792, -63.8325)); // Samaipata
        listaProvincias.add("Florida");

        mapaProvincias.put("Germán Busch", new LatLng(-17.5917, -63.1561)); // Puerto Suárez
        listaProvincias.add("Germán Busch");

        mapaProvincias.put("Guarayos", new LatLng(-15.8333, -63.5)); // Ascensión de Guarayos
        listaProvincias.add("Guarayos");

        mapaProvincias.put("Ichilo", new LatLng(-17.0833, -64.7167)); // Buena Vista
        listaProvincias.add("Ichilo");

        mapaProvincias.put("Ignacio Warnes", new LatLng(-17.5083, -63.1667)); // Warnes
        listaProvincias.add("Ignacio Warnes");

        mapaProvincias.put("José Miguel de Velasco", new LatLng(-16.8333, -60.75)); // San Ignacio de Velasco
        listaProvincias.add("José Miguel de Velasco");

        mapaProvincias.put("Manuel María Caballero", new LatLng(-17.8167, -64.5167)); // Comarapa
        listaProvincias.add("Manuel María Caballero");

        mapaProvincias.put("Ñuflo de Chávez", new LatLng(-16.0500, -62.9833)); // Concepción
        listaProvincias.add("Ñuflo de Chávez");

        mapaProvincias.put("Obispo Santistevan", new LatLng(-17.3167, -63.2667)); // Montero
        listaProvincias.add("Obispo Santistevan");

        mapaProvincias.put("Sara", new LatLng(-17.0667, -64.8167)); // Portachuelo
        listaProvincias.add("Sara");

        mapaProvincias.put("Vallegrande", new LatLng(-18.4897, -64.1061)); // Vallegrande
        listaProvincias.add("Vallegrande");
    }

    private void removerProvinciaDelSpinner(String provincia) {
        if (listaProvincias.contains(provincia)) {
            listaProvincias.remove(provincia);
            adapterProvincias.notifyDataSetChanged();
        }
    }
}

