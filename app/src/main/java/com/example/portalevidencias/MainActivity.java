package com.example.portalevidencias;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnPerfil).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, PerfilActivity.class)));

        findViewById(R.id.btnFormacionAcademica).setOnClickListener(v ->
                abrirSeccion("Formación académica"));
        findViewById(R.id.btnFormacionExtracurricular).setOnClickListener(v ->
                abrirSeccion("Formación extracurricular"));
        findViewById(R.id.btnExperiencia).setOnClickListener(v ->
                abrirSeccion("Experiencia laboral"));
        findViewById(R.id.btnProyectos).setOnClickListener(v ->
                abrirSeccion("Proyectos / Prácticas"));

        findViewById(R.id.btnHabilidades).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HabilidadesActivity.class)));

        findViewById(R.id.btnIntereses).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, InteresesActivity.class)));

        findViewById(R.id.btnImprimirCV).setOnClickListener(v -> mostrarProximamente());
    }

    private void abrirSeccion(String seccion) {
        Intent intent = new Intent(MainActivity.this, SeccionActivity.class);
        intent.putExtra(SeccionActivity.EXTRA_SECCION, seccion);
        startActivity(intent);
    }

    private void mostrarProximamente() {
        Toast.makeText(this, "Próximamente", Toast.LENGTH_SHORT).show();
    }
}