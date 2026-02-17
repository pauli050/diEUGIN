import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class e8 {
    public static void main(String[] args) {
        int tamaño = 10;
        int[] arreglo = new int[tamaño];
        Random random = new Random();
        Set<Integer> numerosGenerados = new HashSet<>();
        int indice = 0;

        while (indice < tamaño) {
            int numero = random.nextInt(100);

            if (!numerosGenerados.contains(numero)) {
                arreglo[indice++] = numero;
                numerosGenerados.add(numero);
            }
        }

        System.out.println("Arreglo con números aleatorios no repetidos:");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
    }
}
