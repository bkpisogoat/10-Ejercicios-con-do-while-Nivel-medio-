import java.util.Scanner;

public class EjercicioDoWhile6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        do {
            System.out.print("Introduce una edad válida (0-120): ");
            edad = sc.nextInt();
        } while (edad < 0 || edad > 120);
        System.out.println("Edad registrada: " + edad);
        sc.close();
    }
}