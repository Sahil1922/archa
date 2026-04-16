import java.util.*;

// Matrix class
class Matrix {

    private int rows, cols;
    private double[][] data;

    // Constructor for square matrix
    public Matrix(int n) {
        this.rows = n;
        this.cols = n;
        data = new double[n][n];
    }

    // Constructor for rectangular matrix
    public Matrix(int m, int n) {
        this.rows = m;
        this.cols = n;
        data = new double[m][n];
    }

    // Set method
    public void set(int i, int j, double value) {
        data[i][j] = value;
    }

    // Get method
    public double get(int i, int j) {
        return data[i][j];
    }

    // Addition
    public Matrix add(Matrix b) {
        if (this.rows != b.rows || this.cols != b.cols) {
            throw new IllegalArgumentException("Matrix sizes do not match");
        }

        Matrix result = new Matrix(rows, cols);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = this.data[i][j] + b.data[i][j];
            }
        }
        return result;
    }

    // Transpose
    public Matrix transpose() {
        Matrix t = new Matrix(cols, rows);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                t.data[j][i] = data[i][j];
            }
        }
        return t;
    }

    // Multiplication
    public Matrix multiply(Matrix b) {
        if (this.cols != b.rows) {
            throw new IllegalArgumentException("Invalid dimensions for multiplication");
        }

        Matrix result = new Matrix(this.rows, b.cols);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < b.cols; j++) {
                for (int k = 0; k < cols; k++) {
                    result.data[i][j] += this.data[i][k] * b.data[k][j];
                }
            }
        }
        return result;
    }

    // Determinant (recursive)
    public double determinant() {
        if (rows != cols) {
            throw new IllegalArgumentException("Determinant only for square matrix");
        }
        return det(data, rows);
    }

    private double det(double[][] mat, int n) {
        if (n == 1) return mat[0][0];

        double result = 0;
        double[][] sub = new double[n][n];

        for (int x = 0; x < n; x++) {

            int subi = 0;
            for (int i = 1; i < n; i++) {
                int subj = 0;

                for (int j = 0; j < n; j++) {
                    if (j == x) continue;
                    sub[subi][subj++] = mat[i][j];
                }
                subi++;
            }

            result += Math.pow(-1, x) * mat[0][x] * det(sub, n - 1);
        }

        return result;
    }

    // toString method
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(data[i][j]).append("\t");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

// Main class
public class MatrixOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input dimensions
        System.out.print("Enter rows and columns of A: ");
        int m = sc.nextInt();
        int n = sc.nextInt();

        System.out.print("Enter rows and columns of B: ");
        int m2 = sc.nextInt();
        int n2 = sc.nextInt();

        Matrix A = new Matrix(m, n);
        Matrix B = new Matrix(m2, n2);

        // Input A
        System.out.println("Enter elements of A:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A.set(i, j, sc.nextDouble());
            }
        }

        // Input B
        System.out.println("Enter elements of B:");
        for (int i = 0; i < m2; i++) {
            for (int j = 0; j < n2; j++) {
                B.set(i, j, sc.nextDouble());
            }
        }

        try {
            // A + B
            Matrix sum = A.add(B);

            // Transpose of (A + B)
            Matrix result = sum.transpose();

            System.out.println("\nTranspose of (A + B):");
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Additional functionality
        try {
            System.out.println("Multiplication (A * B):");
            System.out.println(A.multiply(B));
        } catch (Exception e) {
            System.out.println("Multiplication not possible");
        }

        try {
            System.out.println("Determinant of A: " + A.determinant());
        } catch (Exception e) {
            System.out.println("Determinant not possible");
        }
    }
}