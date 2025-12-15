import java.util.Random;
import java.util.Scanner;

public class Task4MinorOfMatrix {
    static void print(int[][] a) {
        for (int[] row : a) {
            for (int x : row) System.out.printf("%6d", x);
            System.out.println();
        }
    }

    static int[][] minor(int[][] a, int r, int c) {
        int n = a.length;
        int[][] m = new int[n - 1][n - 1];
        int mi = 0;

        for (int i = 0; i < n; i++) {
            if (i == r) continue;
            int mj = 0;
            for (int j = 0; j < n; j++) {
                if (j == c) continue;
                m[mi][mj++] = a[i][j];
            }
            mi++;
        }
        return m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Розмір матриці n: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = rnd.nextInt(21) - 10;

        System.out.println("\nМатриця:");
        print(a);

        System.out.print("\nІндекс рядка (0..n-1): ");
        int r = sc.nextInt();
        System.out.print("Індекс стовпця (0..n-1): ");
        int c = sc.nextInt();

        int[][] m = minor(a, r, c);

        System.out.println("\nМінор:");
        print(m);
    }
}
