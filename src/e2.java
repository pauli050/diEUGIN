import java.util.Scanner;

public class e2 {
    public static void main(String[] args) {
        char[] letras = new char[26];
        for (int i = 0; i < 26; i++) {
            letras[i] = (char) ('A' + i);
        }

        Scanner scanner = new Scanner(System.in);
        StringBuilder cadena = new StringBuilder();

        while (true) {
            System.out.print("Ingrese una posición (0-25) o -1 para finalizar: ");
            int posicion = scanner.nextInt();

            if (posicion == -1) {
                break;
            } else if (posicion >= 0 && posicion < 26) {
                cadena.append(letras[posicion]);
            } else {
                System.out.println("Error, inserte otro número.");
            }
        }

        System.out.println("Cadena resultante: " + cadena.toString());
    }
}
