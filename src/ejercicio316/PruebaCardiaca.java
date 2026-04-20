//Axel Hernandez y Juan Vallejo
package ejercicio316;
import javax.swing.JOptionPane;

public class PruebaCardiaca {

    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null, " Bienvenidos a la Calculadora de Frecuencia Cardíaca \n" +
                        "Por favor, Complete los datos solicitados.", "Frecuencias Cardíacas", JOptionPane.INFORMATION_MESSAGE);

        // Ingreso de datos con ventanas emergentes
        String primerNombre = JOptionPane.showInputDialog(null,
                "Primer nombre:", "Datos Personales", JOptionPane.QUESTION_MESSAGE);

        String apellido = JOptionPane.showInputDialog(null,
                "Apellido:", "Datos Personales", JOptionPane.QUESTION_MESSAGE);

        int dia = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Día de nacimiento:", "Fecha de Nacimiento", JOptionPane.QUESTION_MESSAGE));

        int mes = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Mes de nacimiento (1-12):", "Fecha de Nacimiento", JOptionPane.QUESTION_MESSAGE));

        int anio = Integer.parseInt(JOptionPane.showInputDialog(null,
                "Año de nacimiento:", "Fecha de Nacimiento", JOptionPane.QUESTION_MESSAGE));

        // Creamos el objeto indicado
        FrecuenciaCardiaca persona = new FrecuenciaCardiaca(primerNombre, apellido, mes, dia, anio);

        // Mostrar resultados en ventana emergente , utilizamos un formato que investigamos
        // Construir el mensaje por separado
        String resultado = "RESULTADOS\n\n" +
                "Nombre             : " + persona.getPrimerNombre() + " " + persona.getApellido() + "\n" +
                "Fecha de nacimiento: " + persona.getDiaNacimiento() + "/" + persona.getMesNacimiento() + "/" + persona.getAnioNacimiento() + "\n\n" +
                "Edad               : " + persona.calcularEdad() + " años\n" +
                "Frecuencia máxima  : " + persona.calcularFrecuenciaMaxima() + " ppm\n" +
                "Rango esperado     : " + persona.calcularFrecuenciaMinima() + " - " + persona.calcularFrecuenciaMaximaEsperada() + " ppm\n\n" +
                "Nota: Consulte a un médico antes de iniciar un programa de ejercicios.";

        // Mostrar la ventana limpia y simple
        JOptionPane.showMessageDialog(null, resultado, "Resultados", JOptionPane.INFORMATION_MESSAGE);
        System.out.println(persona);
    }
}