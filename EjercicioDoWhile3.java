import java.util.Scanner;

public class EjercicioDoWhile3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, suma = 0;
        do {
            System.out.print("Ingresa un número (0 para terminar): ");
            num = sc.nextInt();
            suma += num;
        } while (num != 0);
        System.out.println("La suma total es: " + suma);
        sc.close();
    }
}