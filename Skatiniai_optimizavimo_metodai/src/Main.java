import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Tiesiniu_lygciu();
    }

    static void Tiesiniu_lygciu() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Įveskite kiek yra tiesinių lygčių (n): ");
        int n = sc.nextInt();

        // Sukuriame išplėstinę matricą [A | b]
        double[][] M = new double[n][n + 1];

        System.out.println("Įveskite koeficientus (A | b):");
        for (int i = 0; i < n; i++) {
            System.out.printf("Eilutė %d (įveskite %d skaičius): ", i + 1, n + 1);
            for (int j = 0; j < n + 1; j++) {
                M[i][j] = sc.nextDouble();
            }
        }

        // Gauso eliminacija su daliniu sukeitimu
        for (int k = 0; k < n; k++) {
            // Pivotas (rasti eilutę su didžiausiu absoliučiu elementu stulpelyje)
            int maxRow = k;
            for (int i = k + 1; i < n; i++) {
                if (Math.abs(M[i][k]) > Math.abs(M[maxRow][k])) {
                    maxRow = i;
                }
            }

            // Sukaitome eilutes
            double[] temp = M[k];
            M[k] = M[maxRow];
            M[maxRow] = temp;

            // Eliminacija žemiau pagrindinės įstrižainės
            for (int i = k + 1; i < n; i++) {
                double factor = M[i][k] / M[k][k];
                for (int j = k; j <= n; j++) {
                    M[i][j] -= factor * M[k][j];
                }
            }
        }

        // Atgalinė eiga (Back Substitution)
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double sum = 0;
            for (int j = i + 1; j < n; j++) {
                sum += M[i][j] * x[j];
            }
            x[i] = (M[i][n] - sum) / M[i][i];
        }

        // Spausdiname rezultatą
        System.out.println("\nSprendinys:");
        for (int i = 0; i < n; i++) {
            System.out.printf("x%d = %.2f%n", i + 1, x[i]);
        }
    }
}
