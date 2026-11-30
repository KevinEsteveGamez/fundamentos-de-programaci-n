import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Proyecto: a2261330032_tarea14_patrones
 * Archivo: PatronesMatriz20x20.java
 * Tarea 14: Implementacion del algoritmo PatronesMatriz20x20 en Java
 * integrando las funciones de apoyo del Capitulo 3 y el modelo de
 * sistema de menu del Capitulo 4.
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class PatronesMatriz20x20 {

    private static final int TAM = 20;
    private static final BufferedReader LECTURA_CONSOLA = new BufferedReader(new InputStreamReader(System.in));

    // =========================================================================
    // FUNCIONES DE APOYO DEL LIBRO - CAPITULO 3
    // =========================================================================

    /**
     * Genera la cadena visual de opciones del menu (Cap. 3, Secc. 3.3.1 - for-each).
     */
    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        for (String info : opciones) {
            cadena = cadena + info + "\n";
        }
        return cadena;
    }

    /**
     * Muestra un texto y lee una linea por consola (Cap. 3, Secc. 3.4.1).
     */
    public static String Dialogo(String texto) throws IOException {
        String cadena;
        System.out.print(texto + " : ");
        cadena = LECTURA_CONSOLA.readLine();
        return cadena;
    }

    /**
     * Limpia espacios externos con trim() y retorna null si esta vacio (Cap. 3, Secc. 3.5).
     */
    public static String Leer(String texto) throws IOException {
        String cadena = Dialogo(texto);
        if (cadena != null) {
            cadena = cadena.trim();
            if (cadena.isEmpty()) {
                cadena = null;
            }
        } else {
            cadena = null;
        }
        return cadena;
    }

    /**
     * Despliega el encabezado, las opciones y solicita la eleccion (Cap. 3, Secc. 3.4.2).
     */
    public static String DesplegarMenu(String Titulo1, String[] menu) throws IOException {
        String cadena;
        cadena = "\n" + Titulo1 + "\n\n";
        cadena = cadena + MostrarMenu(menu);
        cadena = cadena + "\n Que opcion deseas ";
        return Leer(cadena);
    }

    /**
     * Valida si una cadena representa un numero entero (Cap. 3, Secc. 3.5.1).
     */
    public static boolean EsNumeroEntero(String dato) {
        if (dato == null || dato.isEmpty()) return false;
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /**
     * Valida si una cadena representa un numero decimal (Cap. 3, Secc. 3.5.2).
     */
    public static boolean EsNumeroDouble(String dato) {
        if (dato == null || dato.isEmpty()) return false;
        boolean valido = false;
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) {
                if (c == '.' && !valido) valido = true;
                else return false;
            }
        }
        return valido;
    }

    /**
     * Selector de validacion numerica (Cap. 3, Secc. 3.5.3).
     */
    public static boolean EvaluarNumerico(String dato, int tipo) {
        boolean valido = false;
        switch (tipo) {
            case 1: valido = EsNumeroEntero(dato); break;
            case 2: valido = EsNumeroDouble(dato); break;
        }
        return valido;
    }

    /**
     * Rellena con espacios a la derecha hasta completar un ancho fijo (Cap. 3, Secc. 3.6.1).
     */
    public static String RellenarEspacios(String dato, int tamano) {
        return String.format("%1$-" + tamano + "s", dato);
    }

    /**
     * Obtiene la fecha actual del sistema en formato dd-MM-yyyy (Cap. 3, Secc. 3.7).
     */
    public static String Fecha() {
        Date fecha = new Date();
        SimpleDateFormat formatodia = new SimpleDateFormat("dd-MM-yyyy");
        return formatodia.format(fecha);
    }

    // =========================================================================
    // SUBPROCESOS DE MANIPULACION Y PATRONES EN MATRIZ 20x20
    // =========================================================================

    /**
     * Limpia la matriz dejando solo espacios vacios (indices Java 0..19).
     */
    public static void LimpiarMatriz(String[][] m) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = " ";
            }
        }
    }

    /**
     * Muestra la matriz 20x20 enmarcada en consola.
     * Cada celda se imprime con un espacio separador (2 caracteres por columna)
     * para mantener la proporcion visual cuadrada dentro de los 40 guiones.
     */
    public static void MostrarMatriz(String[][] m) {
        System.out.println();
        System.out.println("+----------------------------------------+");
        for (int i = 0; i < TAM; i++) {
            System.out.print("|");
            for (int j = 0; j < TAM; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+----------------------------------------+");
        System.out.println();
    }

    /**
     * ALGORITMO 1: Cuadrado relleno (10x10 centrado: indices 4..13).
     */
    public static void CuadradoRelleno(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 4; i <= 13; i++) {
            for (int j = 4; j <= 13; j++) {
                m[i][j] = "*";
            }
        }
        System.out.println("Patron: Cuadrado relleno generado.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 2: Cuadrado hueco (bordes en filas/columnas 4 y 13).
     */
    public static void CuadradoHueco(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 4; i <= 13; i++) {
            for (int j = 4; j <= 13; j++) {
                if (i == 4 || i == 13 || j == 4 || j == 13) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Cuadrado hueco generado.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 3: Triangulo rectangulo alineado a la izquierda.
     */
    public static void TrianguloIzq(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= i; j++) {
                m[i][j] = "*";
            }
        }
        System.out.println("Patron: Triangulo izquierdo generado.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 4: Triangulo rectangulo alineado a la derecha.
     */
    public static void TrianguloDer(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= i; j++) {
                m[i][9 - j] = "*";
            }
        }
        System.out.println("Patron: Triangulo derecho generado.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 5: Piramide (triangulo centrado en columna 9).
     */
    public static void Piramide(String[][] m) {
        LimpiarMatriz(m);
        int centro = 9;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= i; j++) {
                m[i][centro - (i - j)] = "*";
                m[i][centro + (i - j)] = "*";
            }
        }
        System.out.println("Patron: Piramide generada.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 6: Piramide invertida.
     */
    public static void PiramideInvertida(String[][] m) {
        LimpiarMatriz(m);
        int centro = 9;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= (9 - i); j++) {
                m[i][centro - (9 - i - j)] = "*";
                m[i][centro + (9 - i - j)] = "*";
            }
        }
        System.out.println("Patron: Piramide invertida generada.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 7: Rombo (parte superior piramide + parte inferior invertida).
     */
    public static void Rombo(String[][] m) {
        LimpiarMatriz(m);
        int centro = 9;
        // Parte superior (piramide, filas 0..9)
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= i; j++) {
                m[i][centro - (i - j)] = "*";
                m[i][centro + (i - j)] = "*";
            }
        }
        // Parte inferior (piramide invertida, filas 10..18)
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j <= (8 - i); j++) {
                m[i + 10][centro - (8 - i - j)] = "*";
                m[i + 10][centro + (8 - i - j)] = "*";
            }
        }
        System.out.println("Patron: Rombo generado.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 8: Diagonal principal.
     */
    public static void DiagonalPrincipal(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            m[i][i] = "*";
        }
        System.out.println("Patron: Diagonal principal generada.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 9: Diagonal secundaria.
     */
    public static void DiagonalSecundaria(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            m[i][19 - i] = "*";
        }
        System.out.println("Patron: Diagonal secundaria generada.");
        MostrarMatriz(m);
    }

    /**
     * ALGORITMO 10: X (ambas diagonales cruzadas).
     */
    public static void Equis(String[][] m) {
        LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            m[i][i] = "*";
            m[i][19 - i] = "*";
        }
        System.out.println("Patron: X (diagonales cruzadas) generada.");
        MostrarMatriz(m);
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    public static void MenuPatrones(String[][] matriz) throws IOException {
        String[] datosMenuPatrones = {
            "1. Cuadrado relleno",
            "2. Cuadrado hueco",
            "3. Triangulo rectangulo izquierdo",
            "4. Triangulo rectangulo derecho",
            "5. Piramide",
            "6. Piramide invertida",
            "7. Rombo",
            "8. Diagonal principal",
            "9. Diagonal secundaria",
            "10. X (ambas diagonales)",
            "11. Mostrar matriz actual",
            "0. Salir"
        };

        String opcion = "0";
        String membrete = "===== MENU DE PATRONES (MATRIZ 20x20) =====\n"
                        + "Fecha: " + Fecha() + " | Matricula: 2261330032\n"
                        + "-------------------------------------------";

        do {
            opcion = DesplegarMenu(membrete, datosMenuPatrones);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1":  CuadradoRelleno(matriz); break;
                    case "2":  CuadradoHueco(matriz); break;
                    case "3":  TrianguloIzq(matriz); break;
                    case "4":  TrianguloDer(matriz); break;
                    case "5":  Piramide(matriz); break;
                    case "6":  PiramideInvertida(matriz); break;
                    case "7":  Rombo(matriz); break;
                    case "8":  DiagonalPrincipal(matriz); break;
                    case "9":  DiagonalSecundaria(matriz); break;
                    case "10": Equis(matriz); break;
                    case "11": MostrarMatriz(matriz); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        String[][] matriz = new String[TAM][TAM];
        LimpiarMatriz(matriz);
        MenuPatrones(matriz);
    }
}
