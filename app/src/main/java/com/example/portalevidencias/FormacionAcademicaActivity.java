package com.example.portalevidencias;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class FormacionAcademicaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_formacion_academica);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnAgregar).setOnClickListener(v ->
                startActivity(new Intent(FormacionAcademicaActivity.this, NuevaEvidenciaActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<String> nombres = new ArrayList<>();
        for (Evidencia e : Evidencia.LISTA) {
            nombres.add(e.getNombre());
        }

        ListView lista = findViewById(R.id.listaEvidencias);
        lista.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombres));
    }
}