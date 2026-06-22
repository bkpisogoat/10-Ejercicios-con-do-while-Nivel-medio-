import java.util.Scanner;

public class EjercicioDoWhile10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int salir;
        do {
            System.out.print("Ingresa la temperatura en Celsius: ");
            double celsius = sc.nextDouble();
            double fahrenheit = (celsius * 9 / 5) + 32;
            System.out.println("Equivale a: " + fahrenheit + " °F");
            System.out.print("¿Deseas salir? (1: Sí, 0: No): ");
            salir = sc.nextInt();
        } while (salir != 1);
        sc.close();
    }
}