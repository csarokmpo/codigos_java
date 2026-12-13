import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tablas de multiplicar");
        System.out.println("Introduce un entero");
        Scanner sc = new Scanner(System.in);
        int x = 0;
        try {
            x = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, introduce un número entero.");
        } finally {
            sc.close();
        }
        System.out.println("Tabla del " + x + ".");
        for (int i = 0; i < 10; i++) {
            System.out.println(x + "*" + i + " = " + x * i + ".");
        }
    }
}