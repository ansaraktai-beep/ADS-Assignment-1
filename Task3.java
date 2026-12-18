import java.util.Scanner;

public class Task3 {
    static long callsSlow = 0;
    static long callsFast = 0;
    static long powSlow(long a, long n, long m) {
        callsSlow++;
        if (n == 0) return 1 % m;
        return (a % m * powSlow(a, n - 1, m)) % m;
    }

    static long powFast(long a, long n, long m) {
        callsFast++;
        if (n == 0) return 1 % m;
        long half = powFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 != 0) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, n, m: ");
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        if (m <= 0 || n < 0) {
            System.out.println("Invalid input: m must be > 0 and n >= 0");
            return;
        }

        callsSlow = 0;
        long resSlow = powSlow(a, n, m);
        System.out.println("Slow: " + resSlow + " (calls: " + callsSlow + ")");

        callsFast = 0;
        long resFast = powFast(a, n, m);
        System.out.println("Fast: " + resFast + " (calls: " + callsFast + ")");
    }
}