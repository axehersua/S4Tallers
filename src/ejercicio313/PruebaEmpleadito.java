package ejercicio313;
//Axel Hernandez y Juan Vallejo
import javax.swing.JOptionPane;

public class PruebaEmpleadito {
    public static void main(String[] args) {
        // Datos para el primer empleado
        String nombre1 = JOptionPane.showInputDialog("Ingrese nombre del Empleado 1:");
        String apellido1 = JOptionPane.showInputDialog("Ingrese apellido del Empleado 1:");
        double salario1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese salario mensual del Empleado 1:"));
        Empleadito emp1 = new Empleadito(nombre1, apellido1, salario1);

        // Datos para el segundo empleado
        String nombre2 = JOptionPane.showInputDialog("Ingrese nombre del Empleado 2:");
        String apellido2 = JOptionPane.showInputDialog("Ingrese apellido del Empleado 2:");
        double salario2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese salario mensual del Empleado 2:"));
        Empleadito emp2 = new Empleadito(nombre2, apellido2, salario2);

        // Mostrar salarios anuales iniciales
        String salida = String.format("Salarios Iniciales Anuales:%n" +
                        "%s %s: $%.2f%n%s %s: $%.2f",
                emp1.getPrimerNombre(), emp1.getApellidoPaterno(), emp1.obtenerSalarioAnual(),
                emp2.getPrimerNombre(), emp2.getApellidoPaterno(), emp2.obtenerSalarioAnual());

        JOptionPane.showMessageDialog(null, salida);

        // Aplicar aumento del 10%
        emp1.aumentarSalario(10);
        emp2.aumentarSalario(10);

        // Mostrar salarios anuales con aumento
        String salidaAumento = String.format("Salarios Anuales con 10%% de aumento:%n" + "%s %s: $%.2f%n%s %s: $%.2f",
                emp1.getPrimerNombre(), emp1.getApellidoPaterno(), emp1.obtenerSalarioAnual(),
                emp2.getPrimerNombre(), emp2.getApellidoPaterno(), emp2.obtenerSalarioAnual());

        JOptionPane.showMessageDialog(null, salidaAumento);
    }
}
