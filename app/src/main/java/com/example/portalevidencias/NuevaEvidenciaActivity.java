package com.example.portalevidencias;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class NuevaEvidenciaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_nueva_evidencia);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String extra = getIntent().getStringExtra(SeccionActivity.EXTRA_SECCION);
        final String seccion = (extra != null) ? extra : "General";

        EditText etNombre = findViewById(R.id.etNombre);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            if (nombre.isEmpty()) {
                Toast.makeText(this, "Escribe un nombre", Toast.LENGTH_SHORT).show();
            } else {
                Evidencia.LISTA.add(new Evidencia(seccion, nombre));
                String mensaje = "Guardada: " + nombre + " (total: " + Evidencia.LISTA.size() + ")";
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}