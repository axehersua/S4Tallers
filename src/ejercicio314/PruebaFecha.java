//Axel Hernandez y Juan Vallejo
package ejercicio314;

import java.util.Scanner;

public class PruebaFecha {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("\n");
        System.out.println("         SISTEMA DE FECHAS          ");
        System.out.println("\n");

        System.out.println("\n--- Ingrese la Fecha ---");
        System.out.print("Mes  (1-12): ");
        int mes = entrada.nextInt();
        System.out.print("Día  (1-31): ");
        int dia = entrada.nextInt();
        System.out.print("Año       : ");
        int anio = entrada.nextInt();

        // Creamos objeto Fecha
        Fecha fecha = new Fecha(mes, dia, anio);

        // Mostramos con mostrarFecha()
        System.out.println("\n Tu Fecha Ingresada es: ");
        fecha.mostrarFecha();

        // Aqui hacemos una apartado para la prueba de setters
        //System.out.println("\nPrueba de actualización con setters");
        //fecha.setMes(12);
        //fecha.setDia(25);
        //fecha.setAnio(2025);
        //System.out.print("Fecha actualizada -> "); fecha.mostrarFecha();

        // Aqui hacemos una apartado para la prueba de toString y getters
        //System.out.println("\nPrueba de toString y getters ");
        //System.out.println("toString: " + fecha);
        //System.out.println("Mes : " + fecha.getMes());
        //System.out.println("Día : " + fecha.getDia());
        //System.out.println("Año : " + fecha.getAnio());

        entrada.close();
    }
}