import java.util.Scanner;

public class GaussDeterminantas {

    public static double gaussdeterminant(double[][] matrix) {
        int n = matrix.length;
        double det = 1;
        int swapCount = 0;

        for (int i = 0; i < n; i++) {
            // Surandame pivot elementą (didžiausias absoliutus) eilutė i
            int maxRow = i;
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(matrix[k][i]) > Math.abs(matrix[maxRow][i])) {
                    maxRow = k;
                }
            }

            // Jei pivot elementas yra 0, determinantas = 0
            if (matrix[maxRow][i] == 0) return 0;

            // Eilučių keitimas
            if (i != maxRow) {
                double[] temp = matrix[i];
                matrix[i] = matrix[maxRow];
                matrix[maxRow] = temp;
                swapCount++;
            }

            // Eliminuojame elementus žemiau pivot
            for (int k = i + 1; k < n; k++) {
                double factor = matrix[k][i] / matrix[i][i];
                for (int j = i; j < n; j++) {
                    matrix[k][j] -= factor * matrix[i][j];
                }
            }
        }

        // Determinantas = įstrižainės elementų sandauga
        for (int i = 0; i < n; i++) {
            det *= matrix[i][i];
        }

        // Jei buvo eilučių keitimų, determinanto ženklas pasikeičia
        if (swapCount % 2 != 0) det = -det;

        return det;
    }

    public static void printMatrix(double[][] matrix) {
        System.out.println("Matrica:");
        for (double[] row : matrix) {
            for (double elem : row) {
                System.out.printf("%8.2f", elem);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Įveskite kvadratinės matricos dydį (vienas skaičius, n x n): ");
        int n = scanner.nextInt();

        double[][] matrix = new double[n][n];

        System.out.println("Įveskite matricos elementus po vieną:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Įveskite elementą a[" + (i + 1) + "][" + (j + 1) + "]: ");
                matrix[i][j] = scanner.nextDouble();
            }
        }

        printMatrix(matrix);
        double det = gaussdeterminant(matrix);
        System.out.println("Matricos determinantas (Gauso schema): " + det);
    }
}
