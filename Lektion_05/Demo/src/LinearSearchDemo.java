public class LinearSearchDemo {

    public static void Demo() {
        int[] numbers = { 8, 3, 5, 4, 6, 1 };

        int target = 4;
        int index = linearSearch(numbers, target);

        if (index != -1) {
            System.out.println("Värdet " + target + " hittades på index " + index);
        } else {
            System.out.println("Värdet " + target + " hittades inte.");
        }
    }

    /**
     * Utför en linjär sökning i en array.
     *
     * @param arr   array att söka i
     * @param value värdet vi letar efter
     * @return index för värdet, eller -1 om det inte hittas
     */
    public static int linearSearch(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i; // Returnera index om vi hittade värdet
            }
        }
        return -1; // Hittades inte
    }
}
