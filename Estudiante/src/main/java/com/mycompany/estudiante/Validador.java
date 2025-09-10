/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estudiante;

/**
 *
 * @author lechu
 */
import java.util.*;

public class Validador {

    public static List<Estudiante> obtenerDuplicados(Grupo g1, Grupo g2) {
        List<Estudiante> duplicados = new ArrayList<>(g1.getEstudiantes());
        duplicados.retainAll(g2.getEstudiantes());
        return duplicados;
    }

    public static int contarUnicos(Grupo g1, Grupo g2) {
        Set<Estudiante> unicos = new HashSet<>();
        unicos.addAll(g1.getEstudiantes());
        unicos.addAll(g2.getEstudiantes());
        return unicos.size();
    }
}
