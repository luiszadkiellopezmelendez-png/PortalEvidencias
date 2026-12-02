

package com.example.portalevidencias;

import java.util.ArrayList;
import java.util.List;

public class Evidencia {

    public static final List<Evidencia> LISTA = new ArrayList<>();

    private final String seccion;
    private final String nombre;

    public Evidencia(String seccion, String nombre) {
        this.seccion = seccion;
        this.nombre = nombre;
    }

    public String getSeccion() {
        return seccion;
    }

    public String getNombre() {
        return nombre;
    }
}