import java.util.Scanner;

public class RecursiveSortedArray {
    static boolean isSorted(int[] a, int index) {
        if (index >= a.length - 1) {
            return true;
        }
        if (a[index] > a[index + 1]) {
            return false;
        }
        return isSorted(a, index + 1);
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
        if (isSorted(a, 0)) {
            System.out.println("Sorted");
        } else {
            System.out.println("Not sorted");
        }
    }
}
