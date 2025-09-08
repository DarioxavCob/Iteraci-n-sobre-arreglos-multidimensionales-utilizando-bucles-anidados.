/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperaturasdiarias;

/**
 *
 * @author dcobo
 */
public class RegistroTemperaturasDiarias {

    public static void main(String[] args) {
        // ciudades, días y semanas
        String[] ciudades = {"Ciudad A: Latacunga ", "Ciudad B: Quito "};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int semanas = 2;
        // matriz 3D: [ciudad][día][semana]
        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];
        // temperaturas
        // Ciudad A - SEMANA 1
        temperaturas[0][0][0] = 20.5; // LUNES
        temperaturas[0][1][0] = 21.0; // MARTES
        temperaturas[0][2][0] = 19.8; // MIERCOLES
        temperaturas[0][3][0] = 22.1; // JUEVES
        temperaturas[0][4][0] = 20.0; // VIERNES
        temperaturas[0][5][0] = 18.5; // SABADO
        temperaturas[0][6][0] = 19.0; // DOMINGO
        
        //SEMANA 2
        temperaturas[0][0][1] = 21.5; // Lunes
        temperaturas[0][1][1] = 22.0; // MARTES
        temperaturas[0][2][1] = 20.8; // MIERCOLES
        temperaturas[0][3][1] = 23.1; // JUEVES
        temperaturas[0][4][1] = 21.0; // VIERNES
        temperaturas[0][5][1] = 19.5; // SABADO
        temperaturas[0][6][1] = 20.0; // DOMINGO
        
        // Ciudad B - SEMANA 1
        temperaturas[1][0][0] = 25.0; // LUNES
        temperaturas[1][1][0] = 24.5; // MARTES
        temperaturas[1][2][0] = 26.0; // MIERCOLES
        temperaturas[1][3][0] = 25.5; // JUEVES
        temperaturas[1][4][0] = 24.0; // VIERNES 
        temperaturas[1][5][0] = 23.5; // SABADO
        temperaturas[1][6][0] = 24.0; // DOMINGO
        
        //SEMANA 2
        temperaturas[1][0][1] = 26.0; // LUNES
        temperaturas[1][1][1] = 25.5; // MARTES
        temperaturas[1][2][1] = 27.0; // MIERCOLES
        temperaturas[1][3][1] = 26.5; // JUEVES
        temperaturas[1][4][1] = 25.0; // VIERNES
        temperaturas[1][5][1] = 24.5; // SABADO
        temperaturas[1][6][1] = 25.0; // DOMINGO
        
// promedio de temperaturas por ciudad y semana
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("  Semana %d: Promedio = %.2f °C%n", s + 1, promedio);
            }
            System.out.println();
        }
    }
}