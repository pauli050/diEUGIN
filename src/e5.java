import java.util.Arrays;

public class e5 {
    public static void main(String[] args) {
        int[] array = new int[10];
        Arrays.fill(array, 7);

        System.out.println("Array relleno con 7:");
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}
