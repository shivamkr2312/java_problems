import java.util.Scanner;

public class RecursiveNaturalSum {
    static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sum(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0 || n > 1000) {
            System.out.println("Invalid input");
        } else {
            System.out.println(sum(n));
        }
        sc.close();
    }
}
