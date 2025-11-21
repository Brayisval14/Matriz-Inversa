import java.io.*;
import java.util.*;

public class MatrizInversa {

    // Devuelve la inversa de A (n x n) o null si no es invertible
    public static double[][] gaussJordanInverse(double[][] A) {
        int n = A.length;
        double eps = 1e-12;

        // matriz aumentada [A | I]
        double[][] aug = new double[n][2*n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(A[i], 0, aug[i], 0, n);
            for (int j = 0; j < n; j++) aug[i][n + j] = (i == j) ? 1.0 : 0.0;
        }

        for (int col = 0; col < n; col++) {
            // pivoteo parcial: buscar fila con mayor valor absoluto en columna 'col'
            int sel = col;
            for (int i = col + 1; i < n; i++) {
                if (Math.abs(aug[i][col]) > Math.abs(aug[sel][col])) sel = i;
            }

            if (Math.abs(aug[sel][col]) < eps) {
                return null; // singular
            }

            // intercambiar filas col <-> sel
            if (sel != col) {
                double[] tmp = aug[col];
                aug[col] = aug[sel];
                aug[sel] = tmp;
            }

            // normalizar fila pivote
            double piv = aug[col][col];
            for (int j = 0; j < 2*n; j++) aug[col][j] /= piv;

            // eliminar en otras filas
            for (int i = 0; i < n; i++) {
                if (i == col) continue;
                double factor = aug[i][col];
                if (Math.abs(factor) < eps) continue;
                for (int j = 0; j < 2*n; j++) {
                    aug[i][j] -= factor * aug[col][j];
                }
            }
        }

        // extraer la parte derecha como inversa
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(aug[i], n, inv[i], 0, n);
        }
        return inv;
    }

    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"));
             PrintWriter pw = new PrintWriter("output.txt")) {

            String line = br.readLine();
            if (line == null) {
                System.out.println("Error: input.txt vacío");
                pw.println("Error: input.txt vacío");
                return;
            }

            int n = Integer.parseInt(line.trim());
            double[][] A = new double[n][n];

            for (int i = 0; i < n; i++) {
                line = br.readLine();
                if (line == null) {
                    System.out.println("Error: datos insuficientes en input.txt");
                    pw.println("Error: datos insuficientes en input.txt");
                    return;
                }
                String[] parts = line.trim().split("\\s+");
                if (parts.length < n) {
                    System.out.println("Error: fila " + (i+1) + " tiene menos de " + n + " valores");
                    pw.println("Error: fila " + (i+1) + " tiene menos de " + n + " valores");
                    return;
                }
                for (int j = 0; j < n; j++) A[i][j] = Double.parseDouble(parts[j]);
            }

            double[][] inv = gaussJordanInverse(A);

            if (inv == null) {
                pw.println("La matriz no es invertible");
                System.out.println("La matriz no es invertible.");
                return;
            }

            // escribir con 6 decimales y separadas por espacio
            Locale.setDefault(Locale.US);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (j > 0) pw.print(" ");
                    pw.printf(Locale.US, "%.6f", inv[i][j]);
                }
                pw.println();
            }

            System.out.println("Matriz inversa calculada. Revisa output.txt");

        } catch (FileNotFoundException e) {
            System.out.println("Error: input.txt no encontrado");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
