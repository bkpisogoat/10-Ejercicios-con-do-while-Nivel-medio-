import java.util.Scanner;

public class EjercicioDoWhile8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, intentos = 0;
        do {
            System.out.print("Ingresa un número par: ");
            numero = sc.nextInt();
            intentos++;
        } while (numero % 2 != 0);
        System.out.println("¡Válido! Te tomó " + intentos + " intento(s).");
        sc.close();
    }
}