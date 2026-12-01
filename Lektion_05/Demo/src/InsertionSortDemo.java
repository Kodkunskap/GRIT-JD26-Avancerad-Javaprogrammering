public class InsertionSortDemo {

    public static void Demo() {
        int[] numbers = {8, 3, 5, 4, 6, 1};

        System.out.println("Före sortering:");
        printArray(numbers);

        insertionSort(numbers);

        System.out.println("Efter sortering:");
        printArray(numbers);
    }

    public static void insertionSort(int[] arr) {
        // Vi börjar på index 1 eftersom elementet på index 0
        // redan är "sorterat" i sin egen lilla lista.
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];       // Elementet vi vill placera rätt
            int j = i - 1;

            // Flytta alla element som är större än 'key'
            // ett steg till höger.
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            // Placera 'key' på rätt position.
            arr[j + 1] = key;
        }
    }

    private static void printArray(int[] arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

}
