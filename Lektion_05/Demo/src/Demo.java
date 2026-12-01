import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {
        System.out.println("""
                1. Insertion Sort
                2. Merge Sort
                3. Linjär sökning
                4. Binär sökning
                """);
        System.out.println("Demo: ");
        Scanner sc = new Scanner(System.in);
        int i = 0;
        try {
            i = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Ogiltig inmatning");
            return;
        }

        switch(i) {
            case 1:
                InsertionSortDemo.Demo();
                break;
            case 2:
                MergeSortDemo.Demo();
                break;
            case 3:
                LinearSearchDemo.Demo();
                break;
            case 4:
                BinarySearchDemo.Demo();
                break;
            default:
                System.out.println("Ogiltigt val");
        }
    }

}
