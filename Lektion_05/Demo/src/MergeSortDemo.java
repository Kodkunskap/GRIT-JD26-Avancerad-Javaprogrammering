public class MergeSortDemo {

    // Testprogram
    public static void Demo() {
        int[] numbers = { 8, 3, 5, 4, 6, 1 };

        System.out.println("Före sortering:");
        printArray(numbers);

        mergeSort(numbers);

        System.out.println("Efter sortering:");
        printArray(numbers);
    }

    public static void mergeSort(int[] arr) {
        if (arr.length < 2) {
            return; // En array med 0 eller 1 element är redan sorterad
        }

        int mid = arr.length / 2;

        // Dela arrayen i två delar
        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];

        System.arraycopy(arr, 0, left, 0, mid);
        System.arraycopy(arr, mid, right, 0, arr.length - mid);

        // Sortera vänster och höger del rekursivt
        mergeSort(left);
        mergeSort(right);

        // Slå ihop delarna
        merge(arr, left, right);
    }

    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0; // index i left
        int j = 0; // index i right
        int k = 0; // index i arr (den sammanfogade)

        // Jämför elementen från båda delarna och lägg in det minsta
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        // Om det finns element kvar i vänstra delen
        while (i < left.length) {
            arr[k++] = left[i++];
        }

        // Om det finns element kvar i högra delen
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }

    private static void printArray(int[] arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
