//Axel Hernandez y Juan Vallejo
package ejercicio313;

public class Empleadito {
    private String primerNombre;
    private String apellidoPaterno;
    private double salarioMensual;

    // Constructor que inicializa las tres variables de instancia
    public Empleadito(String primerNombre, String apellidoPaterno, double salarioMensual) {
        this.primerNombre = primerNombre;
        this.apellidoPaterno = apellidoPaterno;
        // Validación: Solo establecer si es positivo
        if (salarioMensual > 0.0) {  //Se pone 0.0 pára que reconozca valores decimales menores a solo 0.
            this.salarioMensual = salarioMensual;
        }
    }

    //Aqui usamo metodos para establecer y obtener (getters y setters)
    public void setPrimerNombre(String nombre) { this.primerNombre = nombre; }
    public String getPrimerNombre() { return primerNombre; }

    public void setApellidoPaterno(String apellido) {
        this.apellidoPaterno = apellido;
    }
    public String getApellidoPaterno() {
        return apellidoPaterno;
    }
    public void setSalarioMensual(double salario) {
        if (salario > 0.0) {
            this.salarioMensual = salario;
        }
    }
    public double getSalarioMensual() {
        return salarioMensual;
    }

    //Metodo para obtener el salario anual
    public double obtenerSalarioAnual() {
        return salarioMensual * 12;
    }

    //Metodo para aumentar el salario en un porcentaje
    public void aumentarSalario(double porcentaje) {
        this.salarioMensual = salarioMensual + (salarioMensual * porcentaje / 100);
    }
}
