import java.io.IOException;
import java.util.Random;

/**
 * Proyecto: a2261330032_tarea15_matrices
 * Archivo: OperacionesMatrices20x20.java
 * Tarea 15 (Parte 1): Implementacion del algoritmo OperacionesMatrices20x20 en Java
 * integrando funciones de apoyo del Capitulo 3 (UtilidadesCap3) y el modelo de
 * sistema de menu del Capitulo 4 (do-while + switch).
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class OperacionesMatrices20x20 {

    private static final int TAM = 20;
    private static final Random ALEATORIO = new Random();

    // =========================================================================
    // SUBPROCESOS DE CARGA Y VISUALIZACION (MATRICES 20x20 EN BASE 0..19)
    // =========================================================================

    public static void LlenarManual(int[][] m, String nombre) throws IOException {
        System.out.println("Llenando matriz " + nombre + " (20x20):");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = UtilidadesCap3.LeerEnteroSeguro(
                    "Ingrese " + nombre + "[" + (i + 1) + "," + (j + 1) + "]"
                );
            }
        }
        System.out.println("Matriz " + nombre + " llenada correctamente.");
    }

    public static void LlenarAleatorio(int[][] m, String nombre) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = ALEATORIO.nextInt(9) + 1;
            }
        }
        System.out.println("Matriz " + nombre + " llenada con valores aleatorios.");
    }

    public static void MostrarMatriz(int[][] m, String nombre) {
        System.out.println();
        System.out.println("===== MATRIZ " + nombre + " =====");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                System.out.print(UtilidadesCap3.RellenarEspacios(String.valueOf(m[i][j]), 5));
            }
            System.out.println();
        }
        System.out.println();
    }

    // =========================================================================
    // OPERACIONES MATRICIALES (1..12 DEL ALGORITMO)
    // =========================================================================

    private static void MultiplicarInterno(int[][] m1, int[][] m2, int[][] res) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                res[i][j] = 0;
                for (int k = 0; k < TAM; k++) {
                    res[i][j] += m1[i][k] * m2[k][j];
                }
            }
        }
    }

    public static void SumaMatrices(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Suma A + B realizada.");
        MostrarMatriz(c, "C = A + B");
    }

    public static void RestaMatrices(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                c[i][j] = a[i][j] - b[i][j];
            }
        }
        System.out.println("Resta A - B realizada.");
        MostrarMatriz(c, "C = A - B");
    }

    public static void MultiplicacionMatrices(int[][] a, int[][] b, int[][] c) {
        MultiplicarInterno(a, b, c);
        System.out.println("Multiplicacion A x B realizada.");
        MostrarMatriz(c, "C = A x B");
    }

    public static void Transpuesta(int[][] a, int[][] c) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                c[i][j] = a[j][i];
            }
        }
        System.out.println("Transpuesta de A realizada.");
        MostrarMatriz(c, "C = A^T");
    }

    public static void Escalar(int[][] a, int[][] c) throws IOException {
        int k = UtilidadesCap3.LeerEnteroSeguro("Ingrese el escalar k");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                c[i][j] = a[i][j] * k;
            }
        }
        System.out.println("Multiplicacion por escalar realizada.");
        MostrarMatriz(c, "C = A x k");
    }

    public static void Identidad(int[][] c) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                c[i][j] = (i == j) ? 1 : 0;
            }
        }
        System.out.println("Matriz identidad generada.");
        MostrarMatriz(c, "I (identidad)");
    }

    public static void Traza(int[][] a) {
        int suma = 0;
        for (int i = 0; i < TAM; i++) {
            suma += a[i][i];
        }
        System.out.println("La traza de A es: " + suma);
    }

    public static void EsSimetrica(int[][] a) {
        boolean esSim = true;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (a[i][j] != a[j][i]) {
                    esSim = false;
                }
            }
        }
        if (esSim) {
            System.out.println("La matriz A ES SIMETRICA (A = A^T).");
        } else {
            System.out.println("La matriz A NO es simetrica.");
        }
    }

    public static void SumaElementos(int[][] a) {
        int suma = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                suma += a[i][j];
            }
        }
        System.out.println("La suma de todos los elementos de A es: " + suma);
    }

    public static void MayorMenor(int[][] a) {
        int mayor = a[0][0];
        int menor = a[0][0];
        int posMayF = 0, posMayC = 0;
        int posMenF = 0, posMenC = 0;

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (a[i][j] > mayor) {
                    mayor = a[i][j];
                    posMayF = i;
                    posMayC = j;
                }
                if (a[i][j] < menor) {
                    menor = a[i][j];
                    posMenF = i;
                    posMenC = j;
                }
            }
        }
        System.out.println("Mayor elemento: " + mayor + " en posicion [" + (posMayF + 1) + "," + (posMayC + 1) + "]");
        System.out.println("Menor elemento: " + menor + " en posicion [" + (posMenF + 1) + "," + (posMenC + 1) + "]");
    }

    public static void Hadamard(int[][] a, int[][] b, int[][] c) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                c[i][j] = a[i][j] * b[i][j];
            }
        }
        System.out.println("Producto Hadamard (elemento a elemento) realizado.");
        MostrarMatriz(c, "C = A .* B");
    }

    public static void Potencia(int[][] a, int[][] c) {
        MultiplicarInterno(a, a, c);
        System.out.println("Potencia A^2 realizada.");
        MostrarMatriz(c, "C = A^2");
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    public static void MenuOperacionesMatrices(int[][] a, int[][] b, int[][] c) throws IOException {
        String[] datosMenu = {
            "1. Llenar matriz A manualmente",
            "2. Llenar matriz B manualmente",
            "3. Llenar A y B con numeros aleatorios (1-9)",
            "4. Mostrar matriz A",
            "5. Mostrar matriz B",
            "6. Suma A + B",
            "7. Resta A - B",
            "8. Multiplicacion A x B",
            "9. Transpuesta de A",
            "10. Multiplicacion por escalar (A x k)",
            "11. Matriz identidad 20x20",
            "12. Traza de A (suma diagonal)",
            "13. Determinar si A es simetrica",
            "14. Suma de todos los elementos de A",
            "15. Elemento mayor y menor de A",
            "16. Producto de matrices elemento a elemento (Hadamard)",
            "17. Potencia A^2 (A x A)",
            "0. Salir"
        };

        String opcion = "0";
        String membrete = "===== OPERACIONES CON MATRICES 20x20 =====\n"
                        + "Fecha: " + UtilidadesCap3.Fecha() + " | Matricula: 2261330032\n"
                        + "------------------------------------------";

        do {
            opcion = UtilidadesCap3.DesplegarMenu(membrete, datosMenu);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!UtilidadesCap3.EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1":  LlenarManual(a, "A"); break;
                    case "2":  LlenarManual(b, "B"); break;
                    case "3":
                        LlenarAleatorio(a, "A");
                        LlenarAleatorio(b, "B");
                        break;
                    case "4":  MostrarMatriz(a, "A"); break;
                    case "5":  MostrarMatriz(b, "B"); break;
                    case "6":  SumaMatrices(a, b, c); break;
                    case "7":  RestaMatrices(a, b, c); break;
                    case "8":  MultiplicacionMatrices(a, b, c); break;
                    case "9":  Transpuesta(a, c); break;
                    case "10": Escalar(a, c); break;
                    case "11": Identidad(c); break;
                    case "12": Traza(a); break;
                    case "13": EsSimetrica(a); break;
                    case "14": SumaElementos(a); break;
                    case "15": MayorMenor(a); break;
                    case "16": Hadamard(a, b, c); break;
                    case "17": Potencia(a, c); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        int[][] a = new int[TAM][TAM];
        int[][] b = new int[TAM][TAM];
        int[][] c = new int[TAM][TAM];
        MenuOperacionesMatrices(a, b, c);
    }
}
