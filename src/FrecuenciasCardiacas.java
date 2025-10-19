import java.time.LocalDate;
import java.time.Period;

public class FrecuenciasCardiacas {
    private String fullname;
    private int dia;
    private int mes;
    private int year;

    public String getFullname() {
        return this.fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public int getDia() {
        return this.dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return this.mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getYear() {
        return this.year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public FrecuenciasCardiacas() {
    }

    public FrecuenciasCardiacas(int mes, int dia, int year) {
        this.mes = mes;
        this.dia = dia;
        this.year = year;
    }

    public void DatosPaciente() {
        System.out.println("Nombre  : " + this.fullname);
        System.out.println("Mes     : " + this.mes);
        System.out.println("Dia     : " + this.dia);
        System.out.println("Año     : " + this.year);
    }

    public void CalculosFCM(int year, int mes, int dia) {
        LocalDate hoy = LocalDate.now();
        LocalDate nacimiento = LocalDate.of(year, mes, dia);
        Period edad = Period.between(nacimiento, hoy);
        int Edad = edad.getYears();
        System.out.println("Tiene   : " + edad.getYears());
        int ppm = 220 - edad.getYears();
        System.out.println("La frecuencia Cardiaca maxima en ppm es de   : " + ppm);
        double min = (double)ppm * (double)0.5F;
        double max = (double)ppm * 0.85;
        System.out.println("La frecuencia cardiaca esperada debe estar entre  " + min + " y " + max);
    }
}