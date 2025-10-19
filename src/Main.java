import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FrecuenciasCardiacas persona1 = new FrecuenciasCardiacas();
        Scanner sc = new Scanner(System.in);
        System.out.println("Paciente 1 ");
        System.out.println("Nombre y Apellido");
        persona1.setFullname(sc.nextLine());
        System.out.println("Año de Nacimiento");
        persona1.setYear(sc.nextInt());
        System.out.println("Dia de Nacimiento");
        persona1.setDia(sc.nextInt());
        System.out.println("Mes de Nacimiento");
        persona1.setMes(sc.nextInt());
        System.out.println();
        System.out.println(" Datos del Paciente ");
        persona1.DatosPaciente();
        System.out.println();
        System.out.println("Datos sobre la frecuencia cardiaca");
        persona1.CalculosFCM(persona1.getYear(), persona1.getMes(), persona1.getDia());
    }
}
