// Axel Hernandez y Juan Vallejo
package ejercicio312;

public class Factura {

    private String numeroPieza;
    private String descripcionPieza;
    private int cantidad;
    private double precioPorArticulo;

    // Constructor
    public Factura(String numeroPieza, String descripcionPieza, int cantidad, double precioPorArticulo) {
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        setCantidad(cantidad);
        setPrecioPorArticulo(precioPorArticulo);
    }
    // El setPreciopor y el setCantidad , validan que los datos no puedan ser negativos.
    public void setNumeroPieza(String numeroPieza) {
        this.numeroPieza = numeroPieza;
    }
    public void setDescripcionPieza(String descripcionPieza) {
        this.descripcionPieza = descripcionPieza;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = (cantidad > 0) ? cantidad : 0;
    }
    public void setPrecioPorArticulo(double precioPorArticulo) {
        this.precioPorArticulo = (precioPorArticulo > 0) ? precioPorArticulo : 0;
    }
    // Usamos todos los gets para que cada uno devuela la variable correspondiente
    public String getNumeroPieza() {
        return numeroPieza;
    }
    public String getDescripcionPieza() {
        return descripcionPieza;
    }
    public int getCantidad() {
        return cantidad;
    }
    public double getPrecioPorArticulo() {
        return precioPorArticulo;
    }
    public double obtenerMontoFactura() {
        return cantidad * precioPorArticulo;
    }

    // El override
    @Override
    public String toString() {
        return String.format(
                "FACTURA%n" +
                        "Número de pieza    : %s%n" +
                        "Descripción        : %s%n" +
                        "Cantidad           : %d%n" +
                        "Precio por artículo: $%.2f%n" +
                        "Monto total        : $%.2f",
                numeroPieza, descripcionPieza, cantidad, precioPorArticulo, obtenerMontoFactura()
        );
    }
}
