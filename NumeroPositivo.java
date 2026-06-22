import java.util.Scanner;

public class NumeroPositivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Ingresa un número que sea positivo: ");
            numero = sc.nextInt();
            
            if (numero <= 0) {
                System.out.println("El número no es positivo. Inténtalo de nuevo.");
            }
        } while (numero <= 0);

        System.out.println("¡Perfecto! El número ingresado es: " + numero);
        sc.close();
    }
}