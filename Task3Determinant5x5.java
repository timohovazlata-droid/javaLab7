import java.util.Scanner;

public class Task3Determinant5x5 {
    static double determinant(int[][] m) {
        int n = m.length;
        double[][] a = new double[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = m[i][j];

        double det = 1.0;
        int swaps = 0;

        for (int col = 0; col < n; col++) {
            int pivot = col;
            for (int row = col + 1; row < n; row++) {
                if (Math.abs(a[row][col]) > Math.abs(a[pivot][col])) pivot = row;
            }

            if (Math.abs(a[pivot][col]) < 1e-12) return 0.0;

            if (pivot != col) {
                double[] tmp = a[pivot];
                a[pivot] = a[col];
                a[col] = tmp;
                swaps++;
            }

            double pivotVal = a[col][col];
            det *= pivotVal;

            for (int row = col + 1; row < n; row++) {
                double factor = a[row][col] / pivotVal;
                for (int k = col; k < n; k++) {
                    a[row][k] -= factor * a[col][k];
                }
            }
        }

        if (swaps % 2 == 1) det = -det;
        return det;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        int[][] m = new int[n][n];

        System.out.println("Введіть елементи матриці 5x5 (25 цілих чисел):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("m[" + i + "][" + j + "] = ");
                m[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nМатриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.printf("%6d", m[i][j]);
            System.out.println();
        }

        double det = determinant(m);
        System.out.println("\nВизначник det = " + det);
    }
}
