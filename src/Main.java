import java.io.ByteArrayInputStream;
import java.util.Scanner;

public class Main {

    // O(n) - one recursive call per number from n down to 1
    public static int sumOfSquares(int n) {
        if (n <= 0)
            return 0;
        return n * n + sumOfSquares(n - 1);
    }

    // O(n) - one recursive call per element in the array
    public static int sumOfArray(int[] arr, int n) {
        if (n <= 0)
            return 0;
        return arr[n - 1] + sumOfArray(arr, n - 1);
    }

    // O(n^2) - n+1 calls to sumOfPowers, each calling power which takes O(n)
    public static int sumOfPowers(int b, int n) {
        if (n < 0)
            return 0;
        return power(b, n) + sumOfPowers(b, n - 1);
    }

    // O(n) - multiplies b by itself exp times recursively
    private static int power(int b, int exp) {
        if (exp == 0)
            return 1;
        return b * power(b, exp - 1);
    }

    // O(n) - reads n values recursively, prints after returning so order is reversed
    public static void reverseSequence(Scanner sc, int count) {
        if (count <= 0)
            return;
        int val = sc.nextInt();
        reverseSequence(sc, count - 1);
        System.out.print(val + " ");
    }

    public static void main(String[] args) {
        System.out.println("--- Task 1: Sum of Squares ---");
        System.out.println("sumOfSquares(4) = " + sumOfSquares(4));

        System.out.println("\n--- Task 2: Sum of Array ---");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("sumOfArray({1,2,3,4,5}, 3) = " + sumOfArray(arr, 3));

        System.out.println("\n--- Task 3: Sum of Powers ---");
        System.out.println("sumOfPowers(4, 3) = " + sumOfPowers(4, 3));

        System.out.println("\n--- Task 4: Reverse Sequence ---");
        String input = "3\n1 2 3\n";
        System.out.println("Input: 3 then 1 2 3");
        System.out.print("Reversed: ");
        Scanner sc = new Scanner(new ByteArrayInputStream(input.getBytes()));
        int n = sc.nextInt();
        reverseSequence(sc, n);
        sc.close();
        System.out.println();
    }
}