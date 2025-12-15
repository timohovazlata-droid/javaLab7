import java.util.Random;
import java.util.Scanner;

public class Task5TransposeMatrix {
    static void print(int[][] a) {
        for (int[] row : a) {
            for (int x : row) System.out.printf("%6d", x);
            System.out.println();
        }
    }

    static int[][] transpose(int[][] a) {
        int n = a.length;
        int[][] t = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                t[j][i] = a[i][j];
        return t;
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

        System.out.println("\nПочаткова матриця:");
        print(a);

        int[][] t = transpose(a);

        System.out.println("\nТранспонована матриця:");
        print(t);
    }
}
