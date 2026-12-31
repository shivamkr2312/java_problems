import java.util.Scanner;

public class MatrixRowSums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt(), c = sc.nextInt();
        if (r <= 0 || c <= 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();

        for (int i = 0; i < r; i++) {
            long sum = 0;
            for (int j = 0; j < c; j++)
                sum += a[i][j];
            System.out.println(sum);
        }
        sc.close();
    }
}
