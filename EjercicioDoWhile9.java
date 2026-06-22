import java.util.Scanner;

public class EjercicioDoWhile9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precio, total = 0;
        do {
            System.out.print("Ingresa precio del artículo (0 o negativo para finalizar): ");
            precio = sc.nextDouble();
            if (precio > 0) total += precio;
        } while (precio > 0);
        System.out.println("Total de la compra: $" + total);
        sc.close();
    }
}