import java.util.HashSet;
import java.util.Scanner;

public class RegistroAsistencia {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HashSet<String> asistentes = new HashSet<>();

        System.out.println("Registro de asistencia");
        System.out.println("Introduce nombres, fin para terminar:");

        while (true) {
            String nombre = scanner.nextLine();

            if (nombre.equalsIgnoreCase("fin")) {
                break;
            }

            boolean añadido = asistentes.add(nombre);

            if (añadido) {
                System.out.println("Asistencia registrada.");
            } else {
                System.out.println("Esa persona ya esta registrada.");
            }
        }

        System.out.println("\nLista final de asistentes:");
        for (String persona : asistentes) {
            System.out.println("- " + persona);
        }

        System.out.println("\nTotal asistentes únicos: " + asistentes.size());

        scanner.close();
    }
}
