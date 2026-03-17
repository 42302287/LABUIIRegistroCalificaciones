/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labuiiregistrocalificacionessolucion;

import java.util.Scanner;

/**
 *
 * @author alopezorozco
 */
public class LABUIIRegistroCalificaciones {

    /**
     * @param args the command line arguments
     */
    // TODO 15: Crea un objeto de tipo Scanner para capturar los datos
    // el objeto se debe de llamar teclado
    // TODO 16: Pide que se escriba
    // el nombre del Alumno
    // TODO 17: Captura el nombre del alumno en una variable
    // de tipo String llamada nombre, utiliza el método nextLine() del objeto scanne
    // TODO 18: Crea un objeto de tipo Alumno y pasa en su inicialización
    // la variable nombre       
    // TODO 19: Implementa un for donde pidas las cinco 
    // calificaciones para el alumno
    // TODO 20: Solicita cada calificación:
    // Ejm. "Escribe la calificacion No. " + (i + 1) +": ""
    // TODO 21: Crea una variable de tipo double y lee la calificacion
    // que de de alta el usuario, utiliza el método nextDouble
    // TODO 22: Llama al método setCalificacion del objeto alumno y
    // pásale los parámetros indicados
    // TODO 23: Obten ahora el promedio del alumno
    // no necesitas crear un objeto de tipo CalculadoraPromedio
    // solo escribe el nombre de la clase y llama al método
    // calcularPromedio, crea una variable llamada promedioFinal de tipo double
    // para que asignes el valor obtenido
    // TODO 24: Ahora imprime el nombre del alumno llamando al método getNombre()
    // TODO 25: Imprime enseguida su promedio final




    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        try {
            // Nombre
            System.out.println("Escribe el nombre del alumno:");
            String nombre = teclado.nextLine();

            Alumno alumno = new Alumno(nombre);

            // Calificaciones
            for (int i = 0; i < 5; i++) {

                System.out.println("Escribe la calificacion No. " + (i + 1) + ":");

                try {
                    double leerCalificacion = teclado.nextDouble();
                    alumno.setCalificaciones(leerCalificacion, i);
                    
                } catch (Exception e) {
                    System.out.println("Error: Debes ingresar un número válido o una calificación correcta");
                    teclado.next(); // limpiar entrada
                    i--; // repetir intento
                }
            }

            // Promedio
            double promedioFinal = CalculadoraPromedio.calcularPromedio(alumno);

            System.out.println("Nombre del alumno: " + alumno.getNombre());
            System.out.println("Promedio final: " + promedioFinal);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        teclado.close();
    }
}


