import java.util.Scanner;

public class FibonacciSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0 || n > 93) {
            System.out.println("Use 0 to 93");
        } else {
            long a = 0, b = 1;
            if (n >= 1) System.out.print(a);
            if (n >= 2) System.out.print(" " + b);

            for (int i = 2; i < n; i++) {
                long next = a + b;
                System.out.print(" " + next);
                a = b;
                b = next;
            }
            System.out.println();
        }
        sc.close();
    }
}
