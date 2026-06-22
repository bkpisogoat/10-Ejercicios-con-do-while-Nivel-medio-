import java.util.Scanner;

public class EjercicioDoWhile4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Saludar");
            System.out.println("2. Ver Hora");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
        } while (opcion != 3);
        System.out.println("Has salido del menú.");
        sc.close();
    }
}