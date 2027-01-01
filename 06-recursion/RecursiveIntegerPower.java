import java.util.Scanner;

public class RecursiveIntegerPower {
    static long power(long b, int e) {
        if (e == 0) {
            return 1;
        }
        long half = power(b, e / 2);
        long squared = half * half;

        if (e % 2 == 0) {
            return squared;
        }
        return squared * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int e = sc.nextInt();

        if (b < -10 || b > 10 || e < 0 || e > 18) {
            System.out.println("Invalid input");
        } else {
            System.out.println(power(b, e));
        }
        sc.close();
    }
}
