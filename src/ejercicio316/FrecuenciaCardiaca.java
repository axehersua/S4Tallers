//Axel Hernandez y Juan Vallejo
package ejercicio316;
public class FrecuenciaCardiaca {

    private String primerNombre;
    private String apellido;
    private int mesNacimiento;
    private int diaNacimiento;
    private int anioNacimiento;

    // En est apartado creamos el Constructor
    public FrecuenciaCardiaca(String primerNombre, String apellido, int mesNacimiento, int diaNacimiento,
                              int anioNacimiento) {
        this.primerNombre = primerNombre;
        this.apellido = apellido;
        this.mesNacimiento = mesNacimiento;
        this.diaNacimiento = diaNacimiento;
        this.anioNacimiento = anioNacimiento;
    }

    // En est apartado creamos los Setters
    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setMesNacimiento(int mesNacimiento) {
        this.mesNacimiento = mesNacimiento;
    }
    public void setDiaNacimiento(int diaNacimiento) {
        this.diaNacimiento = diaNacimiento;
    }
    public void setAnioNacimiento(int anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }

    // En est apartado creamos los Getters
    public String getPrimerNombre() {
        return primerNombre;
    }
    public String getApellido() {
        return apellido;
    }
    public int getMesNacimiento() {
        return mesNacimiento;
    }
    public int getDiaNacimiento() {
        return diaNacimiento;
    }
    public int getAnioNacimiento() {
        return anioNacimiento;
    }
    // Aqui se calcula la edad
    public int calcularEdad() {
        int anioActual = 2026;
        int mesActual = 4;   // abril
        int diaActual = 19;  // hoy

        int edad = anioActual - anioNacimiento;

        // Si aún no ha llegado el cumpleaños este año, resta 1
        if (mesActual < mesNacimiento || (mesActual == mesNacimiento && diaActual < diaNacimiento)) {
            edad--;
        }
        return edad;
    }

    // Aqui se calcula la frecuencia cardiaca máxima
    public int calcularFrecuenciaMaxima() {
        return 220 - calcularEdad();
    }

    // Aqui se calcula el límite inferior del rango esperado (50%)
    public double calcularFrecuenciaMinima() {
        return calcularFrecuenciaMaxima() * 0.50;
    }

    // Aqui se calcula el límite superior del rango esperado (85%)
    public double calcularFrecuenciaMaximaEsperada() {
        return calcularFrecuenciaMaxima() * 0.85;
    }

    // toString
    @Override
    public String toString() {
        return String.format(
                "Nombre             : %s %s%n" +
                        "Fecha de nacimiento: %d/%d/%d%n" +
                        "Edad               : %d años%n" +
                        "Frecuencia máxima  : %d ppm%n" +
                        "Rango esperado     : %.1f - %.1f ppm",
                primerNombre, apellido,
                diaNacimiento, mesNacimiento, anioNacimiento,
                calcularEdad(),
                calcularFrecuenciaMaxima(),
                calcularFrecuenciaMinima(),
                calcularFrecuenciaMaximaEsperada()
        );
    }

}