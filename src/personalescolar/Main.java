/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personalescolar;

/**
 *
 * @author LENOVO
 */

public class Main {

    public static void main(String[] args) {

        Estudiante estudiante =
                new Estudiante(
                        "Ana López",
                        20,
                        "AALP030201",
                        "Sistemas",
                        4
                );

        Docente docente =
                new Docente(
                        "Carlos Pérez",
                        40,
                        "CAPE850101",
                        "Programación",
                        12000
                );

        Administrativo administrativo =
                new Administrativo(
                        "Laura Gómez",
                        35,
                        "LAGO890212",
                        "Recursos Humanos",
                        "Coordinadora"
                );

        estudiante.mostrarDatosEstudiante();

        System.out.println();

        docente.mostrarDatosDocente();

        System.out.println();

        administrativo.mostrarDatosAdministrativo();
    }
}