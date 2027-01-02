import java.util.Scanner;

public class RecursiveEvenCount {
    static int countEven(int[] a, int index) {
        if (index == a.length) {
            return 0;
        }
        int count = countEven(a, index + 1);
        if (a[index] % 2 == 0) {
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0 || n > 500) {
            System.out.println("Invalid size");
            return;
        }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println(countEven(a, 0));
    }
}
