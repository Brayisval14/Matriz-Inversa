public class MatrizInversa {

    public static double[][] inversa(double[][] m) {
        double det = determinante(m);

        if (det == 0) {
            System.out.println("La matriz no tiene inversa.");
            return null;
        }

        double[][] adj = adjunta(m);
        double[][] inv = new double[m.length][m.length];

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                inv[i][j] = adj[i][j] / det;
            }
        }
        return inv;
    }

    public static double determinante(double[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    public static double[][] adjunta(double[][] m) {
        double[][] adj = new double[2][2];
        adj[0][0] = m[1][1];
        adj[1][1] = m[0][0];
        adj[0][1] = -m[0][1];
        adj[1][0] = -m[1][0];
        return adj;
    }

    public static void main(String[] args) {
        double[][] matriz = {{2, 1}, {5, 3}};
        double[][] inv = inversa(matriz);

        if (inv != null) {
            for (double[] fila : inv) {
                for (double v : fila) System.out.print(v + " ");
                System.out.println();
            }
        }
    }
}

