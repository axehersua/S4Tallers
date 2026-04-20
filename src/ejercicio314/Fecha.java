//Axel Hernandez y Juan Vallejo
package ejercicio314;

public class Fecha {

    private int mes;
    private int dia;
    private int anio;

    // Constructor
    public Fecha(int mes, int dia, int anio) {
        this.mes = mes;
        this.dia = dia;
        this.anio = anio;
    }
    // En este apartado creamos los setters
    public void setMes(int mes) {
        this.mes = mes;
    }
    public void setDia(int dia) {
        this.dia = dia;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }

    // En este apartado creamos los getters
    public int getMes() {
        return mes;
    }
    public int getDia() {
        return dia;
    }
    public int getAnio() {
        return anio;
    }

    // Metodo que muestra la fecha en formato mes/dia/anio
    public void mostrarFecha() {
        System.out.printf("Fecha: %d/%d/%d%n", dia, mes, anio);
    }

    @Override
    public String toString() {
        return String.format("%d/%d/%d", dia, mes, anio);
    }

}