import java.util.Random;

public class ej1 {
    public static void main(String[] args) {
        int[] arreglo = new int[100];
        Random rand = new Random();

        for (int i = 0; i < 100; i++) {
            arreglo[i] = rand.nextInt(100) + 1;
        }

        for (int i = 0; i < 100; i++) {
            System.out.print(arreglo[i] + " ");
        }
    }
}
