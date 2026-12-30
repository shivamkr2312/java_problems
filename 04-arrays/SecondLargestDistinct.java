import java.util.Scanner;

public class SecondLargestDistinct {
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

        long largest = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for (int value : a) {
            if (value > largest) {
                second = largest;
                largest = value;
            } else if (value < largest && value > second) {
                second = value;
            }
        }
        if (second == Long.MIN_VALUE)
            System.out.println("No second largest");
        else
            System.out.println(second);
        sc.close();
    }
}
