import java.util.Arrays;

/**
 * Big-O Notation - Exemplos práticos e Benchmark em Java.
 */
public class BigONotation {

    public static void main(String[] args) {
        int[] data = generateArray(10000);
        int target = data[9999];

        System.out.println("Iniciando Benchmark Big-O Notation...\n");

        // O(1) - Constante
        measureTime("O(1) Constante", () -> constant(data));

        // O(log n) - Logarítmica
        measureTime("O(log n) Logarítmica", () -> logarithmic(data, target));

        // O(n) - Linear
        measureTime("O(n) Linear", () -> linear(data));

        // O(n log n) - Linearítmica
        int[] dataForSort = data.clone();
        measureTime("O(n log n) Linearítmica", () -> linearithmic(dataForSort));

        // O(n^2) - Quadrática (usando um array menor para não travar)
        int[] smallData = generateArray(1000);
        measureTime("O(n^2) Quadrática", () -> quadratic(smallData));

        // O(2^n) - Exponencial (usando um número pequeno)
        measureTime("O(2^n) Exponencial", () -> exponential(20));

        // O(n!) - Fatorial (usando um número muito pequeno)
        measureTime("O(n!) Fatorial", () -> factorial(10));
    }

    public static int constant(int[] array) {
        if (array == null || array.length == 0) return -1;
        return array[0];
    }

    public static int logarithmic(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == target) return mid;
            if (array[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void linear(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int temp = array[i];
        }
    }

    public static void linearithmic(int[] array) {
        Arrays.sort(array); 
    }

    public static void quadratic(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                int temp = array[i] + array[j]; 
            }
        }
    }

    public static long exponential(int n) {
        if (n <= 1) return n;
        return exponential(n - 1) + exponential(n - 2);
    }

    public static void factorial(int n) {
        if (n == 0) return;
        for (int i = 0; i < n; i++) {
            factorial(n - 1);
        }
    }

    private static int[] generateArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }

    private static void measureTime(String name, Runnable method) {
        long startTime = System.nanoTime();
        method.run();
        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;
        System.out.printf("%-30s levou: %8.4f ms%n", name, durationMs);
    }
}