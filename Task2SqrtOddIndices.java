import java.util.Random;
import java.util.Scanner;

public class Task2SqrtOddIndices {
    static void print(double[][] a) {
        for (double[] row : a) {
            for (double x : row) System.out.printf("%10.4f", x);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Введіть кількість рядків: ");
        int r = sc.nextInt();
        System.out.print("Введіть кількість стовпців: ");
        int c = sc.nextInt();

        double[][] a = new double[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = rnd.nextDouble() * 100.0;
            }
        }

        System.out.println("\nПочатковий масив:");
        print(a);

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (i % 2 == 1 || j % 2 == 1) {
                    a[i][j] = Math.sqrt(a[i][j]);
                }
            }
        }

        System.out.println("\nПісля заміни (непарний індекс рядка або стовпця -> sqrt):");
        print(a);
    }
}
