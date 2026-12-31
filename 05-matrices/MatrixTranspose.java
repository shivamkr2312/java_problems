import java.util.Scanner;

public class MatrixTranspose {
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

        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
