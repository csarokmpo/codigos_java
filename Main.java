import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Introduce un entero");
        Scanner sc = new Scanner(System.in);

        try {
            int x = sc.nextInt();

            if (x % 2 == 0) {
                System.out.println("El número introducido es " + x + " y es par.");
            } else {
                System.out.println("El número introducido es " + x + " y es impar.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, introduce un número entero.");
        } finally {
            sc.close();
        }
    }
}
