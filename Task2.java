import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    static int findMax(int[] arr, int n) {
        calls++;
        if (n == 1) return arr[0];
        return Math.max(arr[n - 1], findMax(arr, n - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array is empty");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        calls = 0;
        int maxVal = findMax(arr, n);
        System.out.println("Max: " + maxVal + " (calls: " + calls + ")");
    }
}