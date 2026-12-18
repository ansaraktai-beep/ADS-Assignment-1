import java.util.Scanner;

public class Task4 {
    static long calls = 0;

    static long g(int p, int q, int n) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return g(p, q, n - 1) + g(p, q, n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter p, q, n: ");
        int p = sc.nextInt();
        int q = sc.nextInt();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("n must be >= 0");
            return;
        }

        calls = 0;
        long result = g(p, q, n);
        System.out.println(result + " (calls: " + calls + ")");
    }
}