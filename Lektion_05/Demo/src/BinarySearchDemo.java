public class BinarySearchDemo {

    public static void Demo() {
        int[] numbers = { 1, 3, 4, 5, 6, 8 }; // Sorterad lista

        int target = 5;
        int index = binarySearch(numbers, target);

        if (index != -1) {
            System.out.println("Värdet " + target + " hittades på index " + index);
        } else {
            System.out.println("Värdet " + target + " hittades inte.");
        }
    }

    /**
     * Utför en binär sökning i en sorterad array.
     *
     * @param arr   sorterad array att söka i
     * @param value värdet vi letar efter
     * @return index för värdet eller -1 om det inte hittas
     */
    public static int binarySearch(int[] arr, int value) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == value) {
                return mid; // Hittat!
            } else if (arr[mid] < value) {
                left = mid + 1; // Fortsätt i den högra halvan
            } else {
                right = mid - 1; // Fortsätt i den vänstra halvan
            }
        }

        return -1; // Hittades inte
    }
}
