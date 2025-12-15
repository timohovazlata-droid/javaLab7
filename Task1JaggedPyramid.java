import java.util.Scanner;

public class Task1JaggedPyramid {
    static void printPyramid(int[][] a) {
        for (int i = 0; i < a.length; i++) {

            for (int s = 0; s < a.length - i - 1; s++) System.out.print("  ");
            for (int j = 0; j < a[i].length; j++) System.out.printf("%4d", a[i][j]);
            System.out.println();
        }
    }

    static void printPyramidReverse(int[][] a) {
        for (int i = a.length - 1; i >= 0; i--) {
            for (int s = 0; s < a.length - i - 1; s++) System.out.print("  ");
            for (int j = a[i].length - 1; j >= 0; j--) System.out.printf("%4d", a[i][j]);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть висоту піраміди n: ");
        int n = sc.nextInt();

        int[][] pyramid = new int[n][];
        int value = 1;

        for (int i = 0; i < n; i++) {
            pyramid[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) {
                pyramid[i][j] = value++;
            }
        }

        System.out.println("\nПіраміда (звичайний порядок):");
        printPyramid(pyramid);

        System.out.println("\nПіраміда (зворотній порядок):");
        printPyramidReverse(pyramid);
    }
}
