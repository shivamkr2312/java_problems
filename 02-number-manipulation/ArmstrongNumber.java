import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), temp = n;
        int digits = 0;
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        temp = n;
        long sum = 0;
        do {
            int digit = temp % 10;
            long power = 1;
            for (int i = 0; i < digits; i++)
                power *= digit;
            sum += power;
            temp /= 10;
        } while (temp > 0);

        System.out.println(sum == n);
        sc.close();
    }
}
