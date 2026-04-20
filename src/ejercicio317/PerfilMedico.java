package ejercicio317;
//Axel Hernandez y Juan Vallejo
public class PerfilMedico {

    private String nombre, apellido, sexo;
    private int dia, mes, anio;
    private double altura, peso;

    public PerfilMedico(String nombre, String apellido, String sexo,
                        int dia, int mes, int anio,
                        double altura, double peso) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.altura = altura;
        this.peso = peso;
    }

    // Realizamos los gets
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getSexo() { return sexo; }
    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }

    // Realizamos los sets
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setDia(int dia) { this.dia = dia; }
    public void setMes(int mes) { this.mes = mes; }
    public void setAnio(int anio) { this.anio = anio; }
    public void setAltura(double altura) { this.altura = altura; }
    public void setPeso(double peso) { this.peso = peso; }

    // Estadistico de Edad
    public int calcularEdad() {
        java.time.LocalDate hoy = java.time.LocalDate.now();
        java.time.LocalDate nac = java.time.LocalDate.of(anio, mes, dia);
        return java.time.Period.between(nac, hoy).getYears();
    }

    // Calculamos la frecuencia cardiaca
    public int frecuenciaMaxima() {
        return 220 - calcularEdad();
    }

    public String frecuenciaEsperada() {
        int max = frecuenciaMaxima();
        double min = max * 0.5;
        double maxR = max * 0.85;
        return String.format("%.2f - %.2f", min, maxR);
    }

    // Establecemos el BMI
    public double calcularBMI() {
        double h = altura / 100;
        return peso / (h * h);
    }

    // Establecemos la Categoría BMI
    public String categoriaBMI() {
        double bmi = calcularBMI();

        if (bmi < 18.5) return "Bajo peso";
        else if (bmi < 25) return "Normal";
        else if (bmi < 30) return "Sobrepeso";
        else return "Obeso";
    }
}