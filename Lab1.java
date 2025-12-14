package lab1;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        final int rows = 4;
        final int cols = 5;

        final int n = 14309476;
        final int c5 = mod(n, 5);
        final int c7 = mod(n, 7);
        final int c11 = mod(n, 11);

        System.out.printf("n=%d -> C5=%d, C7=%d, C11=%d%n%n", n, c5, c7, c11);

        try {
            
            float[][] a = generateMatrix(rows, cols);

            System.out.println("Matrix A:");
            printMatrix(a);

            float[][] c = transpose(a);

            System.out.println("\nMatrix C = transpose(A):");
            printMatrix(c);

            double result = sumOddRowsMaxEvenRowsMin(c);

            System.out.printf("%nC11 result (odd rows max + even rows min): %.6f%n", result);

        } catch (IllegalArgumentException ex) {
            System.err.println("Input error: " + ex.getMessage());
        } catch (Exception ex) {
            System.err.println("Unexpected error: " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
    }

    private static int mod(int a, int m) {
        if (m == 0) throw new ArithmeticException("Modulo by zero");
        int r = a % m;
        return (r < 0) ? (r + m) : r;
    }

    private static float[][] generateMatrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Matrix dimensions must be positive");
        }
        float[][] a = new float[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = (float) ((i + 1) * 1.25 + (j + 1) * 0.75 - (i - j) * 0.2);
            }
        }
        return a;
    }

    private static void printMatrix(float[][] m) {
        if (m == null || m.length == 0 || m[0].length == 0) {
            throw new IllegalArgumentException("Matrix is empty");
        }
        int cols = m[0].length;
        for (float[] row : m) {
            if (row.length != cols) {
                throw new IllegalArgumentException("Jagged matrix is not supported");
            }
            for (float v : row) {
                System.out.printf("%10.4f", v);
            }
            System.out.println();
        }
    }

    private static float[][] transpose(float[][] a) {
        int rows = a.length;
        int cols = a[0].length;
        for (int i = 0; i < rows; i++) {
            if (a[i].length != cols) {
                throw new IllegalArgumentException("Jagged matrix is not supported");
            }
        }
        float[][] t = new float[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                t[j][i] = a[i][j];
            }
        }
        return t;
    }

    private static double sumOddRowsMaxEvenRowsMin(float[][] c) {
        double sum = 0.0;
        for (int i = 0; i < c.length; i++) {
            boolean isRowOdd1Based = ((i + 1) % 2 != 0); 
            float extreme = c[i][0];
            for (float v : c[i]) {
                if (isRowOdd1Based) {
                    extreme = Math.max(extreme, v);
                } else {
                    extreme = Math.min(extreme, v);
                }
            }
            sum += extreme;
        }
        return sum;
    }
}
