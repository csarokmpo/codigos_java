import java.util.InputMismatchException;

public class Main {
    static int[] numeros = {12, 5, 8, 20, 3, 15, 7};

    public static void main(String[] args) {
        System.out.println("La suma es: " + suma(numeros));
        System.out.println("El promedio es: " + promedio(numeros));
        System.out.println("El máximo es: " + maximo(numeros));
        System.out.println("El mínimo es: " + minimo(numeros));
    }

    static int suma(int[] arreglo) {
        int resultado = 0;
        for (int i = 0; i < arreglo.length; i++) {
            resultado += arreglo[i];
        }
        return resultado;
    }

    static int promedio(int[] arreglo) {
        int resultado = 0;
        resultado=suma(arreglo)/arreglo.length;
        return resultado;
    }

    static int maximo(int [] arreglo) {
        int maximo = arreglo[0];
        for (int i = 0; i < arreglo.length; i++) {
            if(arreglo[i]>maximo){
                maximo=arreglo[i];
            } 
        }
        return maximo;
    }

    static int minimo(int [] arreglo) {
        int minimo = arreglo[0];
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i]<minimo){
                minimo=arreglo[i];
            }
        }
        return minimo;
    }
}