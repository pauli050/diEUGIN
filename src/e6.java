import java.util.Arrays;

public class e6
{
    public static void main(String[] args) {
        int[] arrayOriginal = {1, 2, 3, 4, 5};
        int[] arrayCopia = Arrays.copyOf(arrayOriginal, arrayOriginal.length);

        System.out.println("Array original:");
        for (int num : arrayOriginal) {
            System.out.print(num + " ");
        }

        System.out.println("\nArray copia:");
        for (int num : arrayCopia) {
            System.out.print(num + " ");
        }
    }
}
