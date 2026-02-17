public class e4 {
    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};
        int[] invertido = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            invertido[i] = original[original.length - 1 - i];
        }

        System.out.print("Array invertido: ");
        for (int num : invertido) {
            System.out.print(num + " ");
        }
    }
}
