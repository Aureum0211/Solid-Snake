/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.estudiante;

/**
 *
 * @author lechu
 */
public class Main {
    public static void main(String[] args) {
        Grupo grupoA = new Grupo("A01", "Grupo A", "Diurno");
        Grupo grupoB = new Grupo("B01", "Grupo B", "Nocturno");

        // Estudiantes
        Estudiante e1 = new Estudiante(101, "Juan", 20);
        Estudiante e2 = new Estudiante(102, "Maria", 19);
        Estudiante e3 = new Estudiante(103, "Pedro", 22);
        Estudiante e4 = new Estudiante(104, "Ana", 21);
        Estudiante e5 = new Estudiante(105, "Carlos", 23);

        // Grupo A
        grupoA.agregarEstudiante(e1);
        grupoA.agregarEstudiante(e2);
        grupoA.agregarEstudiante(e3);

        // Grupo B
        grupoB.agregarEstudiante(e3); // mismo de grupo A
        grupoB.agregarEstudiante(e4);
        grupoB.agregarEstudiante(e5);

        // Imprimir grupos
        System.out.println(grupoA);
        System.out.println(grupoB);

        // Validaciones
        System.out.println("--- Resultados ---");
        System.out.println("Estudiantes en ambos grupos:");
        for (Estudiante e : Validador.obtenerDuplicados(grupoA, grupoB)) {
            System.out.println(" - " + e);
        }

        System.out.println("\nTotal de estudiantes unicos en ambos grupos: "
                + Validador.contarUnicos(grupoA, grupoB));
    }
}
