/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estudiante;

/**
 *
 * @author lechu
 */
import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private String id;
    private String nombre;
    private String horario;
    private List<Estudiante> estudiantes;

    public Grupo(String id, String nombre, String horario) {
        this.id = id;
        this.nombre = nombre;
        this.horario = horario;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append(" (").append(horario).append("  ID: ").append(id).append(")\n");
        sb.append("Lista de Estudiantes:\n");
        for (Estudiante e : estudiantes) {
            sb.append(" - ").append(e.toString()).append("\n");
        }
        return sb.toString();
    }
}
