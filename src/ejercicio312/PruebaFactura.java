package ejercicio312;

import java.util.Scanner;

public class PruebaFactura {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Factura de la Ferreteria : ");

        System.out.print("Ingrese el número de pieza: ");
        String numeroPieza = entrada.nextLine();

        System.out.print("Ingrese la descripción de la pieza: ");
        String descripcion = entrada.nextLine();

        System.out.print("Ingrese la cantidad de artículos: ");
        int cantidad = entrada.nextInt();

        System.out.print("Ingrese el precio por artículo: $");//El precio debe ser con comas
        double precio = entrada.nextDouble();

        // Crear objeto Factura
        Factura factura = new Factura(numeroPieza, descripcion, cantidad, precio);
        System.out.println("\n" + factura);

        // Aqui desarollamos el caso de prueba valor negativo y el  caso de prueba valor corregido en setters

        //System.out.println("\nPrueba de Validación (Con valores negativos) ");
        //Factura facturaInvalida = new Factura("X9999","Tornillo en Cruz",-5,-10);
        //System.out.println(facturaInvalida);
        //System.out.println("La cantidad digitada es incorrecta , los precios y cantidad se disponen en 0");

        //System.out.println("\nPrueba de Validación (Con setters) ");
        //factura.setCantidad(10);
        //factura.setPrecioPorArticulo(25.50);
        //System.out.println("La cantidad actualizada es: " + factura.getCantidad());
        //System.out.printf("El precio actualizado es: $%.2f%n", factura.getPrecioPorArticulo());
        //System.out.printf("El nuevo monto de factura es: $%.2f%n", factura.obtenerMontoFactura());
        entrada.close();
    }
}