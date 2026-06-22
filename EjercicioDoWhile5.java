import java.util.Scanner;
import java.util.Random;

public class EjercicioDoWhile5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secreto = new Random().nextInt(100) + 1;
        int intento;
        do {
            System.out.print("Adivina el número (1-100): ");
            intento = sc.nextInt();
            if (intento < secreto) System.out.println("Es mayor.");
            else if (intento > secreto) System.out.println("Es menor.");
        } while (intento != secreto);
        System.out.println("¡Felicidades! Adivinaste el número.");
        sc.close();
    }
}