import java.util.Scanner;

public class EjercicioDoWhile2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String claveCorrecta = "secreto123";
        String intento;
        do {
            System.out.print("Introduce la contraseña: ");
            intento = sc.nextLine();
        } while (!intento.equals(claveCorrecta));
        System.out.println("Contraseña correcta. Acceso concedido.");
        sc.close();
    }
}