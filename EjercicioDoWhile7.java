import java.util.Scanner;

public class EjercicioDoWhile7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota, suma = 0;
        char continuar;
        do {
            System.out.print("Ingresa una nota: ");
            nota = sc.nextDouble();
            suma += nota;
            System.out.print("¿Deseas ingresar otra nota? (s/n): ");
            continuar = sc.next().charAt(0);
        } while (continuar == 's' || continuar == 'S');
        System.out.println("Total acumulado de notas: " + suma);
        sc.close();
    }
}