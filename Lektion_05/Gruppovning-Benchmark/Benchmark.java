import java.util.Arrays;
import java.util.Random;

/**
 * Gruppövning lektion 5: benchmarka tre sorteringsalgoritmer mot varandra.
 *
 * Kör från terminalen (JDK 11 eller senare, ingen kompilering behövs):
 *     java Benchmark.java
 *
 * eller öppna filen i IntelliJ och kör main-metoden.
 * Ni behöver inte ändra något i koden. Läs utskriften och fyll i resultattabellen.
 */
public class Benchmark {

    /** Liststorlekarna som testas. */
    static final int[] SIZES = {1_000, 10_000, 50_000};

    // ------------------------------------------------------------------
    // Algoritm 1 - Merge sort
    // ------------------------------------------------------------------

    static void mergeSort(int[] arr) {
        int[] buffer = new int[arr.length];
        mergeSort(arr, buffer, 0, arr.length);
    }

    static void mergeSort(int[] arr, int[] buffer, int from, int to) {
        if (to - from < 2) {
            return;
        }
        int mid = (from + to) / 2;
        mergeSort(arr, buffer, from, mid);
        mergeSort(arr, buffer, mid, to);
        merge(arr, buffer, from, mid, to);
    }

    static void merge(int[] arr, int[] buffer, int from, int mid, int to) {
        for (int i = from; i < to; i++) {
            buffer[i] = arr[i];
        }
        int left = from;
        int right = mid;
        for (int i = from; i < to; i++) {
            if (left < mid && (right >= to || buffer[left] <= buffer[right])) {
                arr[i] = buffer[left++];
            } else {
                arr[i] = buffer[right++];
            }
        }
    }

    // ------------------------------------------------------------------
    // Algoritm 2 - Quicksort (sista elementet som pivot)
    // ------------------------------------------------------------------

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    // ------------------------------------------------------------------
    // Algoritm 3 - Bubblesort
    // ------------------------------------------------------------------

    static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // Själva benchmarken - här behöver ni inte ändra något
    // ------------------------------------------------------------------

    interface SortAlgorithm {
        void sort(int[] arr);
    }

    static final String[] NAMES = {"Merge sort", "Quicksort", "Bubblesort"};
    static final SortAlgorithm[] ALGORITHMS = {
            Benchmark::mergeSort, Benchmark::quickSort, Benchmark::bubbleSort
    };

    public static void main(String[] args) {
        System.out.println("=== Benchmark: Merge sort, Quicksort och Bubblesort ===");
        System.out.println("Värmer upp (låter JIT-kompilatorn optimera koden)...");
        warmUp();

        Random random = new Random(42);
        for (int size : SIZES) {
            int[] randomArray = random.ints(size, 0, 1_000_000).toArray();
            int[] sortedArray = randomArray.clone();
            Arrays.sort(sortedArray);
            int[] reversedArray = reverse(sortedArray);

            System.out.println();
            System.out.printf("Storlek n = %,d%n", size);
            System.out.printf("%-12s %16s %16s %16s%n", "Algoritm", "Slumpad (ms)", "Sorterad (ms)", "Omvänd (ms)");
            for (int a = 0; a < ALGORITHMS.length; a++) {
                System.out.printf("%-12s %16s %16s %16s%n", NAMES[a],
                        measure(ALGORITHMS[a], randomArray),
                        measure(ALGORITHMS[a], sortedArray),
                        measure(ALGORITHMS[a], reversedArray));
            }
        }
    }

    /** Sorterar en kopia av arrayen och returnerar tiden i millisekunder som text. */
    static String measure(SortAlgorithm algorithm, int[] original) {
        int[] copy = original.clone();
        try {
            long start = System.nanoTime();
            algorithm.sort(copy);
            long end = System.nanoTime();
            if (!isSorted(copy)) {
                return "FEL";
            }
            return String.format("%.2f", (end - start) / 1_000_000.0);
        } catch (StackOverflowError e) {
            return "StackOverflow!";
        }
    }

    static void warmUp() {
        Random random = new Random(1);
        for (int round = 0; round < 5; round++) {
            int[] array = random.ints(2_000, 0, 1_000_000).toArray();
            for (SortAlgorithm algorithm : ALGORITHMS) {
                algorithm.sort(array.clone());
            }
        }
    }

    static int[] reverse(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - 1 - i];
        }
        return result;
    }

    static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }
}
