public class Main {
    static String texto="La biodiversidad de Morelos";
    public static void main(String[] args) {
        // Convertimos todo a minúsculas para simplificar
        String lower = texto.toLowerCase();

        int cuentaA = 0, cuentaE = 0, cuentaI = 0, cuentaO = 0, cuentaU = 0;

        for (char c : lower.toCharArray()) {
            switch (c) {
                case 'a': cuentaA++; break;
                case 'e': cuentaE++; break;
                case 'i': cuentaI++; break;
                case 'o': cuentaO++; break;
                case 'u': cuentaU++; break;
            }
        }
        System.out.println("Texto: " + texto);
        System.out.println("a = " + cuentaA);
        System.out.println("e = " + cuentaE);
        System.out.println("i = " + cuentaI);
        System.out.println("o = " + cuentaO);
        System.out.println("u = " + cuentaU);
    }
}
