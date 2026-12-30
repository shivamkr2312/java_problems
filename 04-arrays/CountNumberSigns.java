import java.util.Scanner;

public class CountNumberSigns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int positive = 0, negative = 0, zero = 0;
        for (int value : a) {
            if (value > 0) positive++;
            else if (value < 0) negative++;
            else zero++;
        }
        System.out.println(positive + " " + negative + " " + zero);
        sc.close();
    }
}
