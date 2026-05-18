import java.util.ArrayList;
import java.util.Scanner;

public class Estudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> estudiantes = new ArrayList<>();

        System.out.println("--- Ingreso de Estudiantes ---");

        for (int i = 0; i < 5; i++) {
            System.out.print("Escribe el nombre del estudiante: ");
            String nombre = sc.nextLine();

            estudiantes.add(nombre);
        }

        System.out.println("\n--- Lista de Estudiantes ---");

        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println((i+1) + ": " + estudiantes.get(i));
        }
        sc.close();
    }
}