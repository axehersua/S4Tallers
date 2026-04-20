package ejercicio317;
//Axel Hernandez y Juan Vallejo
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Nombre: ");
        String nombre = br.readLine();

        System.out.print("Apellido: ");
        String apellido = br.readLine();

        System.out.print("Sexo: ");
        String sexo = br.readLine();

        System.out.print("Dia nacimiento: ");
        int dia = Integer.parseInt(br.readLine());

        System.out.print("Mes nacimiento: ");
        int mes = Integer.parseInt(br.readLine());

        System.out.print("Año nacimiento: ");
        int anio = Integer.parseInt(br.readLine());

        System.out.print("Altura (cm): ");
        double altura = Double.parseDouble(br.readLine());

        System.out.print("Peso (kg): ");
        double peso = Double.parseDouble(br.readLine());

        PerfilMedico perfil = new PerfilMedico(
                nombre, apellido, sexo, dia, mes, anio, altura, peso
        );

        System.out.println("\n--- PERFIL ---");
        System.out.println("Nombre: " + perfil.getNombre() + " " + perfil.getApellido());
        System.out.println("Sexo: " + perfil.getSexo());
        System.out.println("Fecha: " + perfil.getDia() + "/" + perfil.getMes() + "/" + perfil.getAnio());
        System.out.println("Altura: " + perfil.getAltura() + " cm");
        System.out.println("Peso: " + perfil.getPeso() + " kg");

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Edad: " + perfil.calcularEdad());
        System.out.println("Frecuencia maxima: " + perfil.frecuenciaMaxima());
        System.out.println("Frecuencia esperada: " + perfil.frecuenciaEsperada());

        double bmi = perfil.calcularBMI();
        System.out.printf("BMI: %.2f (%s)%n", bmi, perfil.categoriaBMI());

        System.out.println("\nTabla BMI:");
        System.out.println("<18.5 Bajo peso");
        System.out.println("18.5-24.9 Normal");
        System.out.println("25-29.9 Sobrepeso");
        System.out.println("30+ Obeso");
    }
}