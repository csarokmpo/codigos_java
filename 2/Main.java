import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tablas de multiplicar");
        Scanner sc = new Scanner(System.in);
        int x = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.println("Introduce un entero:");
            try {
                x = sc.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, introduce un numero entero.");
                sc.next();
            }
        }
        sc.close();
        tablaMultiplicar(x);
    }

    static void tablaMultiplicar(int n) {
        System.out.println("Tabla del " + n + ":");
        for (int i = 0; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }
}
