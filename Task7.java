import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    static long countPaths(int r, int c) {
        calls++;
        if (r <= 0 || c <= 0) return 0;
        if (r == 1 || c == 1) return 1;
        return countPaths(r - 1, c) + countPaths(r, c - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter r and c: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        if (r <= 0 || c <= 0) {
            System.out.println("Dimensions must be > 0");
            return;
        }

        calls = 0;
        long paths = countPaths(r, c);
        System.out.println("Paths: " + paths + " (calls: " + calls + ")");
    }
}