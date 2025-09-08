

package com.mycompany.tarea12_grace;

public class Tarea12_grace {

    public static void main(String[] args) {
        // Lista de ciudades
        String[] ciudades = {"Quito", "Guayaquil"};

        // Lista de días de la semana
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        // Número de semanas
        int numeroSemanas = 2;

        // Matriz 3D: ciudad,día,semana
        double[][][] temperaturas = new double[ciudades.length][dias.length][numeroSemanas];

        // Llenar la matriz con temperaturas de ejemplo
        for (int i = 0; i < ciudades.length; i++) {
            for (int j = 0; j < dias.length; j++) {
                for (int k = 0; k < numeroSemanas; k++) {
                    // Temperatura aleatoria entre 15 y 35 grados
                    temperaturas[i][j][k] = 15 + Math.random() * 20;
                }
            }
        }

        // Calcular y mostrar promedio de temperaturas por ciudad y semana
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Ciudad: " + ciudades[i]);
            for (int k = 0; k < numeroSemanas; k++) {
                double suma = 0;
                for (int j = 0; j < dias.length; j++) {
                    suma += temperaturas[i][j][k];
                }
                double promedio = suma / dias.length;
                System.out.printf("  Semana %d - Promedio de temperatura: %.2f°C%n", k + 1, promedio);
            }
            System.out.println(); // Espacio entre ciudades
        }
    }
}
