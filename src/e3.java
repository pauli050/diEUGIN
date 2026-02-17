import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class e3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese el tamaño del array: ");
        int tamaño = scanner.nextInt();

        int[] numeros = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            numeros[i] = random.nextInt(300) + 1;
        }

        int digitoFinal;
        while (true) {
            System.out.print("Ingrese un dígito final (0-9): ");
            digitoFinal = scanner.nextInt();
            if (digitoFinal >= 0 && digitoFinal <= 9) {
                break;
            } else {
                System.out.println("Error, por favor ingrese un dígito entre 0 y 9.");
            }
        }

        ArrayList<Integer> numerosFiltrados = new ArrayList<>();
        for (int num : numeros) {
            if (num % 10 == digitoFinal) {
                numerosFiltrados.add(num);
            }
        }

        System.out.println("Números que terminan en " + digitoFinal + ":");
        for (int num : numerosFiltrados) {
            System.out.println(num);
        }
    }
}
