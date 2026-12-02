package com.example.portalevidencias;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SeccionActivity extends AppCompatActivity {

    public static final String EXTRA_SECCION = "seccion";

    private String seccion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_seccion);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        seccion = getIntent().getStringExtra(EXTRA_SECCION);
        if (seccion == null) {
            seccion = "General";
        }

        TextView tvTitulo = findViewById(R.id.tvTitulo);
        tvTitulo.setText(seccion);

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        findViewById(R.id.btnAgregar).setOnClickListener(v -> {
            Intent intent = new Intent(SeccionActivity.this, NuevaEvidenciaActivity.class);
            intent.putExtra(EXTRA_SECCION, seccion);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<String> nombres = new ArrayList<>();
        for (Evidencia e : Evidencia.LISTA) {
            if (e.getSeccion().equals(seccion)) {
                nombres.add(e.getNombre());
            }
        }

        ListView lista = findViewById(R.id.listaEvidencias);
        lista.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombres));
    }
}