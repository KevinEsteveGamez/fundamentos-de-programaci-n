import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.Random;

/**
 * Proyecto: a2261330032_tarea15_matrices
 * Archivo: OperacionesAvanzadasV3.java
 * Tarea 15 (Parte 2): Implementacion en Java del algoritmo OperacionesAvanzadasV3
 * reutilizando UtilidadesCap3 (Capitulo 3) y el modelo de menu del Capitulo 4.
 *
 * Nota tecnica: El PDF de referencia se interrumpe en la pagina 18 dentro del
 * ordenamiento descendente de SVDSimplificado y antes de GuardarMatriz/CargarMatriz;
 * dichas rutinas se completaron preservando las firmas y el flujo del menu principal.
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class OperacionesAvanzadasV3 {

    private static final int MAX = 50;
    private static final double EPS = 0.000001;
    private static final Random ALEATORIO = new Random();

    // =========================================================================
    // AUXILIARES COMPARTIDOS PARA EVITAR DUPLICACION
    // =========================================================================

    private static void CopiarMatriz(double[][] origen, double[][] destino, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                destino[i][j] = origen[i][j];
            }
        }
    }

    private static void IntercambiarFilas(double[][] m, int filaA, int filaB, int totalCols) {
        for (int j = 0; j < totalCols; j++) {
            double temp = m[filaA][j];
            m[filaA][j] = m[filaB][j];
            m[filaB][j] = temp;
        }
    }

    private static int BuscarPivoteFila(double[][] m, int col, int desdeFila, int n) {
        int pivoteFila = desdeFila;
        for (int i = desdeFila + 1; i < n; i++) {
            if (Math.abs(m[i][col]) > Math.abs(m[pivoteFila][col])) {
                pivoteFila = i;
            }
        }
        return pivoteFila;
    }

    private static void LeerVectorB(double[] b, int n) throws IOException {
        System.out.println("Ingrese vector b:");
        for (int i = 0; i < n; i++) {
            b[i] = UtilidadesCap3.LeerRealSeguro("b[" + (i + 1) + "]");
        }
    }

    private static void ImprimirVectorX(double[] x, int n) {
        for (int i = 0; i < n; i++) {
            System.out.printf(Locale.US, "x[%d] = %.6f%n", i + 1, x[i]);
        }
    }

    // =========================================================================
    // UTILIDADES BASICAS (OPCIONES 1 A 4)
    // =========================================================================

    public static int CambiarTamanio(int nActual) throws IOException {
        int nuevo = UtilidadesCap3.LeerEnteroSeguro("Nuevo tamanio (1-50)");
        if (nuevo < 1 || nuevo > MAX) {
            nuevo = 20;
        }
        System.out.println("Tamanio = " + nuevo);
        return nuevo;
    }

    public static void LlenarAleatorio(double[][] m, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = ALEATORIO.nextInt(9) + 1;
            }
        }
        System.out.println("Matriz aleatoria generada.");
    }

    public static void LlenarManual(double[][] m, int n) throws IOException {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = UtilidadesCap3.LeerRealSeguro("A[" + (i + 1) + "," + (j + 1) + "]");
            }
        }
        System.out.println("Matriz A capturada correctamente.");
    }

    public static void MostrarMatriz(double[][] m, int n, String nombre) {
        System.out.println();
        System.out.println("===== " + nombre + " (" + n + "x" + n + ") =====");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                String val = String.format(Locale.US, "%.4f", m[i][j]);
                System.out.print(UtilidadesCap3.RellenarEspacios(val, 11));
            }
            System.out.println();
        }
        System.out.println();
    }

    // =========================================================================
    // OPERACIONES BASICAS DE ALGEBRA LINEAL (OPCIONES 5 A 8)
    // =========================================================================

    public static void DeterminanteGauss(double[][] a, int n) {
        double[][] m = new double[MAX][MAX];
        CopiarMatriz(a, m, n);
        double det = 1.0;
        double signo = 1.0;
        boolean singular = false;

        for (int k = 0; k < n - 1; k++) {
            int pivoteFila = BuscarPivoteFila(m, k, k, n);
            if (Math.abs(m[pivoteFila][k]) < EPS) {
                singular = true;
                break;
            }
            if (pivoteFila != k) {
                IntercambiarFilas(m, k, pivoteFila, n);
                signo *= -1.0;
            }
            for (int i = k + 1; i < n; i++) {
                double factor = m[i][k] / m[k][k];
                for (int j = k; j < n; j++) {
                    m[i][j] -= factor * m[k][j];
                }
            }
        }

        if (singular || Math.abs(m[n - 1][n - 1]) < EPS) {
            System.out.println("det(A) = 0");
        } else {
            for (int i = 0; i < n; i++) {
                det *= m[i][i];
            }
            System.out.printf(Locale.US, "det(A) = %.6f%n", det * signo);
        }
    }

    public static void InversaGaussJordan(double[][] a, int n, double[][] inv) {
        double[][] m = new double[MAX][MAX * 2];
        boolean singular = false;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = a[i][j];
                m[i][n + j] = (i == j) ? 1.0 : 0.0;
            }
        }

        for (int k = 0; k < n; k++) {
            int pivoteFila = BuscarPivoteFila(m, k, k, n);
            if (Math.abs(m[pivoteFila][k]) < EPS) {
                singular = true;
                break;
            }
            if (pivoteFila != k) {
                IntercambiarFilas(m, k, pivoteFila, 2 * n);
            }
            double pivote = m[k][k];
            for (int j = 0; j < 2 * n; j++) {
                m[k][j] /= pivote;
            }
            for (int i = 0; i < n; i++) {
                if (i != k) {
                    double factor = m[i][k];
                    for (int j = 0; j < 2 * n; j++) {
                        m[i][j] -= factor * m[k][j];
                    }
                }
            }
        }

        if (singular) {
            System.out.println("Matriz singular, sin inversa.");
        } else {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    inv[i][j] = m[i][n + j];
                }
            }
            MostrarMatriz(inv, n, "A^-1");
        }
    }

    public static void RangoMatriz(double[][] a, int n) {
        double[][] m = new double[MAX][MAX];
        CopiarMatriz(a, m, n);
        int fila = 0;
        int rango = 0;

        for (int colPivote = 0; colPivote < n && fila < n; colPivote++) {
            int k = fila;
            while (k < n && Math.abs(m[k][colPivote]) < EPS) {
                k++;
            }
            if (k < n) {
                if (k != fila) {
                    IntercambiarFilas(m, fila, k, n);
                }
                for (int i = fila + 1; i < n; i++) {
                    double factor = m[i][colPivote] / m[fila][colPivote];
                    for (int j = colPivote; j < n; j++) {
                        m[i][j] -= factor * m[fila][j];
                    }
                }
                rango++;
                fila++;
            }
        }
        System.out.println("Rango = " + rango);
    }

    public static void ResolverSistema(double[][] a, int n, double[] b, double[] x) throws IOException {
        double[][] m = new double[MAX][MAX + 1];
        LeerVectorB(b, n);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = a[i][j];
            }
            m[i][n] = b[i];
        }

        boolean singular = false;
        for (int k = 0; k < n; k++) {
            int pivoteFila = BuscarPivoteFila(m, k, k, n);
            if (Math.abs(m[pivoteFila][k]) < EPS) {
                singular = true;
                break;
            }
            if (pivoteFila != k) {
                IntercambiarFilas(m, k, pivoteFila, n + 1);
            }
            double pivote = m[k][k];
            for (int j = 0; j <= n; j++) {
                m[k][j] /= pivote;
            }
            for (int i = 0; i < n; i++) {
                if (i != k) {
                    double factor = m[i][k];
                    for (int j = 0; j <= n; j++) {
                        m[i][j] -= factor * m[k][j];
                    }
                }
            }
        }

        if (singular) {
            System.out.println("Sin solucion unica.");
        } else {
            for (int i = 0; i < n; i++) {
                x[i] = m[i][n];
            }
            ImprimirVectorX(x, n);
        }
    }

    // =========================================================================
    // FACTORIZACIONES (OPCIONES 9 A 13)
    // =========================================================================

    public static void FactorizacionLU(double[][] a, int n, double[][] l, double[][] u) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                l[i][j] = 0.0;
                u[i][j] = 0.0;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double suma = 0.0;
                for (int k = 0; k < i; k++) {
                    suma += l[i][k] * u[k][j];
                }
                u[i][j] = a[i][j] - suma;
            }
            l[i][i] = 1.0;
            if (Math.abs(u[i][i]) < EPS) {
                System.out.println("Pivote ~0 en U[" + (i + 1) + "," + (i + 1) + "].");
            } else {
                for (int j = i + 1; j < n; j++) {
                    double suma = 0.0;
                    for (int k = 0; k < i; k++) {
                        suma += l[j][k] * u[k][i];
                    }
                    l[j][i] = (a[j][i] - suma) / u[i][i];
                }
            }
        }
        System.out.println("LU completada.");
        MostrarMatriz(l, n, "L");
        MostrarMatriz(u, n, "U");
    }

    public static void ResolverLU(double[][] a, int n, double[][] l, double[][] u, double[] b, double[] x) throws IOException {
        double[] y = new double[MAX];
        LeerVectorB(b, n);
        if (l[0][0] == 0.0) {
            FactorizacionLU(a, n, l, u);
        }

        for (int i = 0; i < n; i++) {
            double suma = 0.0;
            for (int j = 0; j < i; j++) {
                suma += l[i][j] * y[j];
            }
            y[i] = b[i] - suma;
        }

        for (int i = n - 1; i >= 0; i--) {
            double suma = 0.0;
            for (int j = i + 1; j < n; j++) {
                suma += u[i][j] * x[j];
            }
            if (Math.abs(u[i][i]) < EPS) {
                System.out.println("Sistema singular.");
                return;
            }
            x[i] = (y[i] - suma) / u[i][i];
        }
        ImprimirVectorX(x, n);
    }

    public static void Cholesky(double[][] a, int n, double[][] l) {
        boolean positiva = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                l[i][j] = 0.0;
            }
        }

        for (int i = 0; i < n && positiva; i++) {
            for (int j = 0; j <= i; j++) {
                double suma = 0.0;
                for (int k = 0; k < j; k++) {
                    suma += l[i][k] * l[j][k];
                }
                if (i == j) {
                    if (a[i][i] - suma <= 0.0) {
                        System.out.println("A no es definida positiva (falla en [" + (i + 1) + "]).");
                        positiva = false;
                        break;
                    }
                    l[i][j] = Math.sqrt(a[i][i] - suma);
                } else {
                    if (Math.abs(l[j][j]) < EPS) {
                        l[i][j] = 0.0;
                    } else {
                        l[i][j] = (a[i][j] - suma) / l[j][j];
                    }
                }
            }
        }

        if (positiva) {
            System.out.println("Cholesky completada (A = L * L^T).");
            MostrarMatriz(l, n, "L");
        }
    }

    public static void ResolverCholesky(double[][] a, int n, double[][] l, double[] b, double[] x) throws IOException {
        double[] y = new double[MAX];
        LeerVectorB(b, n);
        if (l[0][0] == 0.0) {
            Cholesky(a, n, l);
        }

        for (int i = 0; i < n; i++) {
            double suma = 0.0;
            for (int j = 0; j < i; j++) {
                suma += l[i][j] * y[j];
            }
            if (Math.abs(l[i][i]) < EPS) {
                System.out.println("L[" + (i + 1) + "," + (i + 1) + "] = 0");
                return;
            }
            y[i] = (b[i] - suma) / l[i][i];
        }

        for (int i = n - 1; i >= 0; i--) {
            double suma = 0.0;
            for (int j = i + 1; j < n; j++) {
                suma += l[j][i] * x[j];
            }
            if (Math.abs(l[i][i]) < EPS) {
                System.out.println("L[" + (i + 1) + "," + (i + 1) + "] = 0");
                return;
            }
            x[i] = (y[i] - suma) / l[i][i];
        }
        ImprimirVectorX(x, n);
    }

    public static void FactorizacionQR(double[][] a, int n, double[][] q, double[][] r) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                r[i][j] = 0.0;
                q[i][j] = a[i][j];
            }
        }

        for (int j = 0; j < n; j++) {
            double suma = 0.0;
            for (int i = 0; i < n; i++) {
                suma += q[i][j] * q[i][j];
            }
            r[j][j] = Math.sqrt(suma);
            if (r[j][j] < EPS) {
                System.out.println("Columna " + (j + 1) + " dependiente. QR puede ser inestable.");
            } else {
                for (int i = 0; i < n; i++) {
                    q[i][j] /= r[j][j];
                }
                for (int k = j + 1; k < n; k++) {
                    double proy = 0.0;
                    for (int i = 0; i < n; i++) {
                        proy += q[i][j] * q[i][k];
                    }
                    r[j][k] = proy;
                    for (int i = 0; i < n; i++) {
                        q[i][k] -= proy * q[i][j];
                    }
                }
            }
        }
        System.out.println("QR completada.");
        MostrarMatriz(q, n, "Q");
        MostrarMatriz(r, n, "R");
    }

    // =========================================================================
    // METODOS ITERATIVOS (OPCIONES 14 Y 15)
    // =========================================================================

    public static void Jacobi(double[][] a, int n, double[] b, double[] x, double[] x0) throws IOException {
        double[] xNuevo = new double[MAX];
        LeerVectorB(b, n);
        double tol = UtilidadesCap3.LeerRealSeguro("Tolerancia (ej 0.0001)");
        int maxIter = UtilidadesCap3.LeerEnteroSeguro("Max iteraciones");

        for (int i = 0; i < n; i++) {
            x[i] = 0.0;
            x0[i] = 0.0;
        }

        int iter = 0;
        boolean convergio = false;
        double error = 0.0;

        while (iter < maxIter && !convergio) {
            for (int i = 0; i < n; i++) {
                double suma = 0.0;
                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        suma += a[i][j] * x0[j];
                    }
                }
                xNuevo[i] = (Math.abs(a[i][i]) < EPS) ? 0.0 : (b[i] - suma) / a[i][i];
            }

            error = 0.0;
            for (int i = 0; i < n; i++) {
                double dif = Math.abs(xNuevo[i] - x0[i]);
                if (dif > error) error = dif;
                x0[i] = xNuevo[i];
                x[i] = xNuevo[i];
            }
            iter++;
            if (error < tol) convergio = true;
        }

        if (convergio) {
            System.out.printf(Locale.US, "Convergencia en %d iters (err=%.6f)%n", iter, error);
            ImprimirVectorX(x, n);
        } else {
            System.out.println("NO convergio en " + maxIter + " iters.");
        }
    }

    public static void GaussSeidel(double[][] a, int n, double[] b, double[] x) throws IOException {
        LeerVectorB(b, n);
        double tol = UtilidadesCap3.LeerRealSeguro("Tolerancia");
        int maxIter = UtilidadesCap3.LeerEnteroSeguro("Max iteraciones");

        for (int i = 0; i < n; i++) {
            x[i] = 0.0;
        }

        int iter = 0;
        boolean convergio = false;
        double error = 0.0;

        while (iter < maxIter && !convergio) {
            error = 0.0;
            for (int i = 0; i < n; i++) {
                double suma = 0.0;
                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        suma += a[i][j] * x[j];
                    }
                }
                if (Math.abs(a[i][i]) < EPS) {
                    System.out.println("Diagonal cero en [" + (i + 1) + "].");
                } else {
                    double anterior = x[i];
                    x[i] = (b[i] - suma) / a[i][i];
                    double dif = Math.abs(x[i] - anterior);
                    if (dif > error) error = dif;
                }
            }
            iter++;
            if (error < tol) convergio = true;
        }

        if (convergio) {
            System.out.printf(Locale.US, "Convergencia en %d iters (err=%.6f)%n", iter, error);
            ImprimirVectorX(x, n);
        } else {
            System.out.println("NO convergio en " + maxIter + " iters.");
        }
    }

    // =========================================================================
    // VALORES PROPIOS Y SVD SIMPLIFICADO (OPCIONES 16 A 18)
    // =========================================================================

    public static void PotenciaIterada(double[][] a, int n, double[] x0) throws IOException {
        double[] y = new double[MAX];
        double tol = UtilidadesCap3.LeerRealSeguro("Tolerancia");
        int maxIter = UtilidadesCap3.LeerEnteroSeguro("Max iteraciones");

        for (int i = 0; i < n; i++) {
            x0[i] = 1.0;
        }

        int iter = 0;
        double lambda = 0.0;
        double lambdaAnt = 0.0;
        boolean convergio = false;

        while (iter < maxIter && !convergio) {
            for (int i = 0; i < n; i++) {
                double suma = 0.0;
                for (int j = 0; j < n; j++) {
                    suma += a[i][j] * x0[j];
                }
                y[i] = suma;
            }

            double norma = 0.0;
            int idxMax = 0;
            for (int i = 0; i < n; i++) {
                if (Math.abs(y[i]) > norma) {
                    norma = Math.abs(y[i]);
                    idxMax = i;
                }
            }

            if (norma < EPS) {
                System.out.println("Norma ~0, vector trivial.");
                break;
            }

            for (int i = 0; i < n; i++) {
                x0[i] = y[i] / norma;
            }
            lambda = y[idxMax] / x0[idxMax];
            double error = Math.abs(lambda - lambdaAnt);
            lambdaAnt = lambda;
            iter++;
            if (error < tol && iter > 1) {
                convergio = true;
            }
        }

        if (convergio) {
            System.out.println("Convergencia en " + iter + " iters.");
            System.out.printf(Locale.US, "Valor propio dominante: %.6f%n", lambda);
            System.out.println("Vector propio:");
            for (int i = 0; i < n; i++) {
                System.out.printf(Locale.US, "v[%d] = %.6f%n", i + 1, x0[i]);
            }
        } else {
            System.out.printf(Locale.US, "NO convergio. Ultimo lambda: %.6f%n", lambda);
        }
    }

    public static void JacobiEigen(double[][] a, int n, double[] eigvals, double[][] v) throws IOException {
        double[][] m = new double[MAX][MAX];
        CopiarMatriz(a, m, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                v[i][j] = (i == j) ? 1.0 : 0.0;
            }
        }

        double tol = UtilidadesCap3.LeerRealSeguro("Tolerancia (ej 0.0001)");
        int maxIter = 100 * n * n;
        int iter = 0;
        double off;

        do {
            off = 0.0;
            int p = 0, q = Math.min(1, n - 1);
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (Math.abs(m[i][j]) > off) {
                        off = Math.abs(m[i][j]);
                        p = i;
                        q = j;
                    }
                }
            }
            if (off > tol) {
                double app = m[p][p];
                double aqq = m[q][q];
                double apq = m[p][q];
                double theta = (aqq - app) / (2.0 * apq);
                double t = (theta >= 0.0)
                    ? 1.0 / (theta + Math.sqrt(1.0 + theta * theta))
                    : -1.0 / (-theta + Math.sqrt(1.0 + theta * theta));
                double c = 1.0 / Math.sqrt(1.0 + t * t);
                double s = t * c;

                for (int k = 0; k < n; k++) {
                    if (k != p && k != q) {
                        double temp = m[k][p];
                        m[k][p] = c * temp - s * m[k][q];
                        m[k][q] = s * temp + c * m[k][q];
                        m[p][k] = m[k][p];
                        m[q][k] = m[k][q];
                    }
                }
                m[p][p] = c * c * app - 2.0 * s * c * apq + s * s * aqq;
                m[q][q] = s * s * app + 2.0 * s * c * apq + c * c * aqq;
                m[p][q] = 0.0;
                m[q][p] = 0.0;

                for (int k = 0; k < n; k++) {
                    double temp = v[k][p];
                    v[k][p] = c * temp - s * v[k][q];
                    v[k][q] = s * temp + c * v[k][q];
                }
                iter++;
            }
        } while (off > tol && iter < maxIter);

        System.out.println("Iteraciones: " + iter);
        System.out.println("Valores propios (diagonal de M):");
        for (int i = 0; i < n; i++) {
            eigvals[i] = m[i][i];
            System.out.printf(Locale.US, "lambda[%d] = %.6f%n", i + 1, eigvals[i]);
        }
        System.out.println();
        System.out.println("Vectores propios (columnas de V):");
        MostrarMatriz(v, n, "V (columnas = vectores propios)");
    }

    public static void SVDSimplificado(double[][] a, int n, double[] s) throws IOException {
        double[][] at = new double[MAX][MAX];
        double[][] ata = new double[MAX][MAX];
        double[][] v = new double[MAX][MAX];
        double[] eigvals = new double[MAX];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                at[i][j] = a[j][i];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double suma = 0.0;
                for (int k = 0; k < n; k++) {
                    suma += at[i][k] * a[k][j];
                }
                ata[i][j] = suma;
            }
        }

        System.out.println("Calculando valores propios de A^T A...");
        JacobiEigen(ata, n, eigvals, v);

        System.out.println();
        System.out.println("Valores singulares (sqrt de eigvals, orden descendente):");
        for (int i = 0; i < n; i++) {
            s[i] = Math.sqrt(Math.abs(eigvals[i]));
        }
        // Ordenamiento burbuja descendente (completado desde pag. 18 del PDF)
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (s[j] > s[i]) {
                    double temp = s[i];
                    s[i] = s[j];
                    s[j] = temp;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.printf(Locale.US, "sigma[%d] = %.6f%n", i + 1, s[i]);
        }
    }

    // =========================================================================
    // PERSISTENCIA EN ARCHIVO (OPCIONES 19 Y 20 COMPLETADAS)
    // =========================================================================

    public static void GuardarMatriz(double[][] a, int n) throws IOException {
        String ruta = UtilidadesCap3.Leer("Nombre de archivo para guardar (Enter = matriz_A.txt)");
        if (ruta == null) ruta = "matriz_A.txt";

        try (PrintWriter escritor = new PrintWriter(new FileWriter(ruta))) {
            escritor.println(n);
            for (int i = 0; i < n; i++) {
                StringBuilder fila = new StringBuilder();
                for (int j = 0; j < n; j++) {
                    if (j > 0) fila.append(" ");
                    fila.append(String.format(Locale.US, "%.6f", a[i][j]));
                }
                escritor.println(fila);
            }
        }
        System.out.println("Matriz A (" + n + "x" + n + ") guardada en " + ruta);
    }

    public static int CargarMatriz(double[][] a, int nActual) throws IOException {
        String ruta = UtilidadesCap3.Leer("Nombre de archivo para cargar (Enter = matriz_A.txt)");
        if (ruta == null) ruta = "matriz_A.txt";

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
            String primeraLinea = lector.readLine();
            if (primeraLinea == null) {
                System.out.println("El archivo esta vacio.");
                return nActual;
            }
            int nuevoN = Integer.parseInt(primeraLinea.trim());
            if (nuevoN < 1 || nuevoN > MAX) {
                System.out.println("Tamanio invalido en archivo.");
                return nActual;
            }
            for (int i = 0; i < nuevoN; i++) {
                String linea = lector.readLine();
                if (linea == null) {
                    System.out.println("Archivo incompleto en la fila " + (i + 1) + ".");
                    return nActual;
                }
                String[] partes = linea.trim().split("\\s+");
                for (int j = 0; j < nuevoN; j++) {
                    a[i][j] = Double.parseDouble(partes[j]);
                }
            }
            System.out.println("Matriz A (" + nuevoN + "x" + nuevoN + ") cargada desde " + ruta);
            MostrarMatriz(a, nuevoN, "A cargada");
            return nuevoN;
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar archivo: " + e.getMessage());
            return nActual;
        }
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    public static void MenuAvanzado(
            double[][] a, double[][] l, double[][] u, double[][] q, double[][] r,
            double[][] v, double[] s, double[][] inv, double[] b, double[] x,
            double[] x0, double[] eigvals) throws IOException {

        String opcion = "0";
        int n = 20;

        do {
            String[] datosMenu = {
                "--- BASICAS ---",
                "1. Cambiar tamanio n",
                "2. Llenar A con aleatorios",
                "3. Llenar A manualmente",
                "4. Mostrar A",
                "5. Determinante por Gauss",
                "6. Inversa por Gauss-Jordan",
                "7. Rango",
                "8. Resolver Ax=b por Gauss-Jordan",
                "--- FACTORIZACIONES ---",
                "9. Factorizacion LU",
                "10. Resolver Ax=b via LU",
                "11. Descomposicion de Cholesky",
                "12. Resolver Ax=b via Cholesky",
                "13. Factorizacion QR (Gram-Schmidt)",
                "--- ITERATIVOS ---",
                "14. Metodo de Jacobi",
                "15. Metodo de Gauss-Seidel",
                "--- VALORES PROPIOS ---",
                "16. Valor propio dominante (potencias)",
                "17. Todos los valores propios (Jacobi simetricas)",
                "--- SVD ---",
                "18. SVD simplificado (valores singulares)",
                "--- ARCHIVOS ---",
                "19. Guardar matriz A en archivo",
                "20. Cargar matriz A desde archivo",
                "0. Salir"
            };

            String membrete = "===== OPERACIONES AVANZADAS v3 =====\n"
                            + "Tamanio actual: " + n + "x" + n + " | Fecha: " + UtilidadesCap3.Fecha() + "\n"
                            + "------------------------------------";

            opcion = UtilidadesCap3.DesplegarMenu(membrete, datosMenu);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!UtilidadesCap3.EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1":  n = CambiarTamanio(n); break;
                    case "2":  LlenarAleatorio(a, n); break;
                    case "3":  LlenarManual(a, n); break;
                    case "4":  MostrarMatriz(a, n, "A"); break;
                    case "5":  DeterminanteGauss(a, n); break;
                    case "6":  InversaGaussJordan(a, n, inv); break;
                    case "7":  RangoMatriz(a, n); break;
                    case "8":  ResolverSistema(a, n, b, x); break;
                    case "9":  FactorizacionLU(a, n, l, u); break;
                    case "10": ResolverLU(a, n, l, u, b, x); break;
                    case "11": Cholesky(a, n, l); break;
                    case "12": ResolverCholesky(a, n, l, b, x); break;
                    case "13": FactorizacionQR(a, n, q, r); break;
                    case "14": Jacobi(a, n, b, x, x0); break;
                    case "15": GaussSeidel(a, n, b, x); break;
                    case "16": PotenciaIterada(a, n, x0); break;
                    case "17": JacobiEigen(a, n, eigvals, v); break;
                    case "18": SVDSimplificado(a, n, s); break;
                    case "19": GuardarMatriz(a, n); break;
                    case "20": n = CargarMatriz(a, n); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        double[][] a = new double[MAX][MAX];
        double[][] l = new double[MAX][MAX];
        double[][] u = new double[MAX][MAX];
        double[][] q = new double[MAX][MAX];
        double[][] r = new double[MAX][MAX];
        double[][] v = new double[MAX][MAX];
        double[] s = new double[MAX];
        double[][] inv = new double[MAX][MAX];
        double[] b = new double[MAX];
        double[] x = new double[MAX];
        double[] x0 = new double[MAX];
        double[] eigvals = new double[MAX];

        MenuAvanzado(a, l, u, q, r, v, s, inv, b, x, x0, eigvals);
    }
}
