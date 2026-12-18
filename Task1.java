import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    static int sumDigits(int n, int b) {
        calls++;
        if (n == 0) return 0;
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n and base b: ");
        int n = sc.nextInt();
        int b = sc.nextInt();

        if (b < 2) {
            System.out.println("Base must be >= 2");
            return;
        }

        int absN = Math.abs(n); // защита от отрицательных чисел
        calls = 0;
        int result = sumDigits(absN, b);
        // если n == 0, функция вернёт 0 за 1 вызов
        System.out.println("Result: " + result + " (calls: " + calls + ")");
    }
}