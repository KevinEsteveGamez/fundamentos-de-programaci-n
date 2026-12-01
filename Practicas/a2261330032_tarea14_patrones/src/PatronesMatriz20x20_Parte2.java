import java.io.IOException;

/**
 * Proyecto: a2261330032_tarea14_patrones
 * Archivo: PatronesMatriz20x20_Parte2.java
 * Tarea 14 (Parte 2): Implementacion del algoritmo PatronesMatriz20x20_Parte2 en Java
 * reutilizando las funciones transversales de apoyo del Capitulo 3 y el modelo
 * de sistema de menu del Capitulo 4 definidos en PatronesMatriz20x20.
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class PatronesMatriz20x20_Parte2 {

    private static final int TAM = 20;

    // =========================================================================
    // SUBPROCESOS DE PATRONES EN MATRIZ 20x20 (INDICES JAVA 0..19)
    // =========================================================================

    /**
     * ALGORITMO 1: Cruz rellena (grosor 3; filas y columnas 8..10 en base 0).
     */
    public static void CruzRellena(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if ((i >= 8 && i <= 10) || (j >= 8 && j <= 10)) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Cruz rellena generada.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 2: Cruz hueca (solo el contorno de la cruz, rango 2..17 en base 0).
     */
    public static void CruzHueca(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                // Contorno horizontal
                if ((i == 8 || i == 10) && (j >= 2 && j <= 17)) {
                    m[i][j] = "*";
                }
                // Contorno vertical
                if ((j == 8 || j == 10) && (i >= 2 && i <= 17)) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Cruz hueca generada.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 3: Tablero de ajedrez (paridad de suma de coordenadas).
     */
    public static void TableroAjedrez(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if ((i + j) % 2 == 0) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Tablero de ajedrez generado.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 4: Lineas horizontales alternas (filas 1,4,7,... en PSeInt -> i % 3 == 0 en Java).
     */
    public static void LineasHorizontales(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            if (i % 3 == 0) {
                for (int j = 0; j < TAM; j++) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Lineas horizontales generado.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 5: Lineas verticales alternas (columnas 1,4,7,... en PSeInt -> j % 3 == 0 en Java).
     */
    public static void LineasVerticales(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int j = 0; j < TAM; j++) {
            if (j % 3 == 0) {
                for (int i = 0; i < TAM; i++) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Lineas verticales generado.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 6: Marco doble (borde externo 0/19 + borde interno 3/16 en base 0).
     */
    public static void MarcoDoble(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                // Borde externo
                if (i == 0 || i == 19 || j == 0 || j == 19) {
                    m[i][j] = "*";
                }
                // Borde interno
                if (i == 3 || i == 16 || j == 3 || j == 16) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Marco doble generado.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 7: Flecha hacia la derecha (punta triangular y cuerpo de grosor 3).
     */
    public static void FlechaDerecha(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        int centro = 9; // equivale a 10 en PSeInt (1..20)
        // Punta de la flecha (triangulo)
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j <= i; j++) {
                m[centro - (i - j)][18 - i] = "*";
                m[centro + (i - j)][18 - i] = "*";
            }
        }
        // Cuerpo de la flecha (linea horizontal de grosor 3)
        for (int j = 0; j < 15; j++) {
            m[centro][j] = "*";
            m[centro - 1][j] = "*";
            m[centro + 1][j] = "*";
        }
        System.out.println("Patron: Flecha derecha generada.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 8: Circulo aproximado usando distancia euclidiana al centro (9.5, 9.5) y radio 8.
     */
    public static void Circulo(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        double cx = 9.5;
        double cy = 9.5;
        double radio = 8.0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                double distancia = Math.sqrt(Math.pow(i - cx, 2) + Math.pow(j - cy, 2));
                if (distancia >= radio - 0.6 && distancia <= radio + 0.6) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Circulo generado.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 9: Espiral cuadrada por capas concentricas (limites arriba, abajo, izquierda, derecha).
     */
    public static void EspiralCuadrada(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        int arriba = 0;
        int abajo = 19;
        int izquierda = 0;
        int derecha = 19;

        while (arriba <= abajo && izquierda <= derecha) {
            // Arriba
            for (int j = izquierda; j <= derecha; j++) {
                m[arriba][j] = "*";
            }
            // Derecha
            for (int i = arriba + 1; i <= abajo; i++) {
                m[i][derecha] = "*";
            }
            // Abajo
            if (arriba < abajo) {
                for (int j = derecha - 1; j >= izquierda; j--) {
                    m[abajo][j] = "*";
                }
            }
            // Izquierda
            if (izquierda < derecha) {
                for (int i = abajo - 1; i >= arriba + 1; i--) {
                    m[i][izquierda] = "*";
                }
            }
            arriba += 2;
            abajo -= 2;
            izquierda += 2;
            derecha -= 2;
        }
        System.out.println("Patron: Espiral cuadrada generada.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    /**
     * ALGORITMO 10: Corazon mediante ecuacion algebraica implicita (x^2 + y^2 - 1)^3 - x^2*y^3 <= 0.
     */
    public static void Corazon(String[][] m) {
        PatronesMatriz20x20.LimpiarMatriz(m);
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                double x = (j - 9.5) / 6.0;
                double y = -(i - 7.0) / 6.0;
                double evaluacion = Math.pow(x * x + y * y - 1.0, 3) - (x * x) * Math.pow(y, 3);
                if (evaluacion <= 0.0) {
                    m[i][j] = "*";
                }
            }
        }
        System.out.println("Patron: Corazon generado.");
        PatronesMatriz20x20.MostrarMatriz(m);
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    /**
     * Menu interactivo Parte 2 usando DesplegarMenu, EvaluarNumerico y Fecha del Cap. 3
     * y control iterativo do-while + switch del Cap. 4.
     */
    public static void MenuPatronesParte2(String[][] matriz) throws IOException {
        String[] datosMenuParte2 = {
            "1. Cruz (+) rellena",
            "2. Cruz hueca (contorno)",
            "3. Tablero de ajedrez",
            "4. Lineas horizontales alternas",
            "5. Lineas verticales alternas",
            "6. Marco doble (borde + borde interno)",
            "7. Flecha hacia la derecha",
            "8. Circulo aproximado",
            "9. Espiral cuadrada",
            "10. Corazon",
            "11. Mostrar matriz actual",
            "0. Salir"
        };

        String opcion = "0";
        String membrete = "===== MENU DE PATRONES (PARTE 2) =====\n"
                        + "Fecha: " + PatronesMatriz20x20.Fecha() + " | Matricula: 2261330032\n"
                        + "--------------------------------------";

        do {
            opcion = PatronesMatriz20x20.DesplegarMenu(membrete, datosMenuParte2);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!PatronesMatriz20x20.EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1":  CruzRellena(matriz); break;
                    case "2":  CruzHueca(matriz); break;
                    case "3":  TableroAjedrez(matriz); break;
                    case "4":  LineasHorizontales(matriz); break;
                    case "5":  LineasVerticales(matriz); break;
                    case "6":  MarcoDoble(matriz); break;
                    case "7":  FlechaDerecha(matriz); break;
                    case "8":  Circulo(matriz); break;
                    case "9":  EspiralCuadrada(matriz); break;
                    case "10": Corazon(matriz); break;
                    case "11": PatronesMatriz20x20.MostrarMatriz(matriz); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        String[][] matriz = new String[TAM][TAM];
        PatronesMatriz20x20.LimpiarMatriz(matriz);
        MenuPatronesParte2(matriz);
    }
}
