import java.io.IOException;
import java.util.Random;

/**
 * Proyecto: a2261330032_tarea17_cadenas
 * Archivo: JuegosConMatrices_v2.java
 * Tarea 17 (Complemento Parte 1): Implementacion de 6 juegos basados en
 * matrices bidimensionales utilizando UtilidadesCap3 (Capitulo 3) y el
 * modelo de sistema de menu del Capitulo 4 (do-while + switch).
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class JuegosConMatrices_v2 {

    private static final Random ALEATORIO = new Random();

    private static String LeerTextoSeguro(String etiqueta) throws IOException {
        String entrada = UtilidadesCap3.Leer(etiqueta);
        return (entrada == null) ? "" : entrada;
    }

    // =========================================================================
    // JUEGO 1: TRES EN RAYA (3x3)
    // =========================================================================

    private static void DibujarTableroTresEnRaya(String[][] tab, boolean conIndices) {
        System.out.println();
        if (conIndices) {
            System.out.println("  1   2   3");
        }
        for (int i = 0; i < 3; i++) {
            System.out.print(conIndices ? (i + 1) + " " : "  ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tab[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println(" ---+---+---");
        }
    }

    private static boolean HayGanadorTresEnRaya(String[][] tab, String marca) {
        for (int i = 0; i < 3; i++) {
            if (tab[i][0].equals(marca) && tab[i][1].equals(marca) && tab[i][2].equals(marca)) return true;
            if (tab[0][i].equals(marca) && tab[1][i].equals(marca) && tab[2][i].equals(marca)) return true;
        }
        if (tab[0][0].equals(marca) && tab[1][1].equals(marca) && tab[2][2].equals(marca)) return true;
        return tab[0][2].equals(marca) && tab[1][1].equals(marca) && tab[2][0].equals(marca);
    }

    public static void TresEnRaya() throws IOException {
        String[][] tab = new String[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] = " ";
            }
        }

        int turno = 1;
        int ganador = 0;
        int jugadas = 0;

        while (ganador == 0 && jugadas < 9) {
            DibujarTableroTresEnRaya(tab, true);
            String marca = (turno == 1) ? "X" : "O";

            System.out.println();
            System.out.println("Turno de " + marca);
            int fila = UtilidadesCap3.LeerEnteroSeguro("Fila (1-3)");
            int col = UtilidadesCap3.LeerEnteroSeguro("Columna (1-3)");

            if (fila >= 1 && fila <= 3 && col >= 1 && col <= 3 && tab[fila - 1][col - 1].equals(" ")) {
                tab[fila - 1][col - 1] = marca;
                jugadas++;
                if (HayGanadorTresEnRaya(tab, marca)) {
                    ganador = turno;
                } else {
                    turno = (turno == 1) ? 2 : 1;
                }
            } else {
                System.out.println("Movimiento invalido.");
            }
        }

        DibujarTableroTresEnRaya(tab, false);
        if (ganador == 1) System.out.println("GANA X!");
        else if (ganador == 2) System.out.println("GANA O!");
        else System.out.println("EMPATE!");
    }

    // =========================================================================
    // JUEGO 2: BUSCAMINAS SIMPLIFICADO 8x8 (10 minas)
    // =========================================================================

    private static void DibujarTableroBuscaminas(int[][] tab, int[][] visible, boolean revelarTodo) {
        System.out.println();
        System.out.print("  ");
        for (int j = 1; j <= 8; j++) System.out.print(j + " ");
        System.out.println();

        for (int i = 0; i < 8; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < 8; j++) {
                if (revelarTodo || visible[i][j] == 1) {
                    if (tab[i][j] == -1) System.out.print("* ");
                    else if (tab[i][j] == 0) System.out.print(". ");
                    else System.out.print(tab[i][j] + " ");
                } else {
                    System.out.print("# ");
                }
            }
            System.out.println();
        }
    }

    public static void Buscaminas() throws IOException {
        int[][] tab = new int[8][8];
        int[][] visible = new int[8][8];

        // Colocar 10 minas
        int minasPuestas = 0;
        while (minasPuestas < 10) {
            int f = ALEATORIO.nextInt(8);
            int c = ALEATORIO.nextInt(8);
            if (tab[f][c] != -1) {
                tab[f][c] = -1;
                minasPuestas++;
            }
        }

        // Contar minas vecinas
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (tab[i][j] != -1) {
                    int cont = 0;
                    for (int r = i - 1; r <= i + 1; r++) {
                        for (int c = j - 1; c <= j + 1; c++) {
                            if (r >= 0 && r < 8 && c >= 0 && c < 8 && tab[r][c] == -1) {
                                cont++;
                            }
                        }
                    }
                    tab[i][j] = cont;
                }
            }
        }

        int vivo = 1;
        int descubiertas = 0;

        while (vivo == 1 && descubiertas < 54) {
            DibujarTableroBuscaminas(tab, visible, false);
            System.out.println("Descubiertas: " + descubiertas + "/54");

            int fila = UtilidadesCap3.LeerEnteroSeguro("Fila (1-8, 0=salir)");
            if (fila == 0) {
                System.out.println("Partida de Buscaminas finalizada por el usuario.");
                return;
            }
            int col = UtilidadesCap3.LeerEnteroSeguro("Columna (1-8)");

            if (fila >= 1 && fila <= 8 && col >= 1 && col <= 8 && visible[fila - 1][col - 1] == 0) {
                int f = fila - 1;
                int c = col - 1;
                visible[f][c] = 1;
                if (tab[f][c] == -1) {
                    System.out.println("BOOM! Pisaste una mina.");
                    vivo = 0;
                } else {
                    descubiertas++;
                    if (tab[f][c] == 0) {
                        for (int r = f - 1; r <= f + 1; r++) {
                            for (int cc = c - 1; cc <= c + 1; cc++) {
                                if (r >= 0 && r < 8 && cc >= 0 && cc < 8
                                        && visible[r][cc] == 0 && tab[r][cc] != -1) {
                                    visible[r][cc] = 1;
                                    descubiertas++;
                                }
                            }
                        }
                    }
                }
            } else {
                System.out.println("Movimiento invalido.");
            }
        }

        if (vivo == 1) {
            System.out.println("GANASTE! Encontraste todas las casillas seguras.");
        } else {
            System.out.println("GAME OVER. Tablero completo:");
            DibujarTableroBuscaminas(tab, visible, true);
        }
    }

    // =========================================================================
    // JUEGO 3: SERPIENTE (SNAKE) 10x10
    // =========================================================================

    private static boolean CeldaOcupadaPorSerpiente(int[][] cuerpo, int largo, int f, int c) {
        for (int i = 0; i < largo; i++) {
            if (cuerpo[i][0] == f && cuerpo[i][1] == c) return true;
        }
        return false;
    }

    private static int[] GenerarComidaLibre(int[][] cuerpo, int largo) {
        int f, c;
        do {
            f = ALEATORIO.nextInt(10);
            c = ALEATORIO.nextInt(10);
        } while (CeldaOcupadaPorSerpiente(cuerpo, largo, f, c));
        return new int[] { f, c };
    }

    public static void Serpiente() throws IOException {
        String[][] tab = new String[10][10];
        int[][] cuerpo = new int[100][2];

        // Iniciar serpiente (equivalente 0-based de [5,5], [5,4], [5,3])
        int largo = 3;
        cuerpo[0][0] = 4; cuerpo[0][1] = 4;
        cuerpo[1][0] = 4; cuerpo[1][1] = 3;
        cuerpo[2][0] = 4; cuerpo[2][1] = 2;

        int[] comida = GenerarComidaLibre(cuerpo, largo);
        int comidaF = comida[0];
        int comidaC = comida[1];
        int dir = 4;
        int juegoActivo = 1;

        while (juegoActivo == 1) {
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    tab[i][j] = ".";
                }
            }
            tab[comidaF][comidaC] = "@";
            for (int i = 0; i < largo; i++) {
                tab[cuerpo[i][0]][cuerpo[i][1]] = (i == 0) ? "O" : "o";
            }

            System.out.println();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    System.out.print(tab[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("Largo: " + largo + " | @=comida | O=cabeza | o=cuerpo");
            System.out.println("W=arriba S=abajo A=izq D=der Q=salir");
            String tecla = LeerTextoSeguro("Movimiento").toLowerCase();

            switch (tecla) {
                case "q": juegoActivo = 0; continue;
                case "w": dir = 1; break;
                case "s": dir = 2; break;
                case "a": dir = 3; break;
                case "d": dir = 4; break;
                default: break; // conserva direccion actual
            }

            int nuevaF = cuerpo[0][0];
            int nuevaC = cuerpo[0][1];
            if (dir == 1) nuevaF--;
            else if (dir == 2) nuevaF++;
            else if (dir == 3) nuevaC--;
            else if (dir == 4) nuevaC++;

            if (nuevaF < 0 || nuevaF >= 10 || nuevaC < 0 || nuevaC >= 10) {
                System.out.println("Chocaste con la pared. GAME OVER.");
                juegoActivo = 0;
            } else if (CeldaOcupadaPorSerpiente(cuerpo, largo, nuevaF, nuevaC)) {
                System.out.println("Te mordiste. GAME OVER.");
                juegoActivo = 0;
            } else {
                boolean crecio = (nuevaF == comidaF && nuevaC == comidaC);
                if (crecio) largo++;
                for (int i = largo - 1; i >= 1; i--) {
                    cuerpo[i][0] = cuerpo[i - 1][0];
                    cuerpo[i][1] = cuerpo[i - 1][1];
                }
                cuerpo[0][0] = nuevaF;
                cuerpo[0][1] = nuevaC;

                if (largo == 100) {
                    System.out.println("GANASTE! Llenaste el tablero.");
                    juegoActivo = 0;
                } else if (crecio) {
                    int[] nuevaComida = GenerarComidaLibre(cuerpo, largo);
                    comidaF = nuevaComida[0];
                    comidaC = nuevaComida[1];
                }
            }
        }
        System.out.println("Juego terminado. Largo final: " + largo);
    }

    // =========================================================================
    // JUEGO 4: DAMAS SIMPLIFICADO 6x6
    // =========================================================================

    private static int ContarPiezas(String[][] tab, String pieza) {
        int cont = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (tab[i][j].equals(pieza)) cont++;
            }
        }
        return cont;
    }

    private static boolean MoverOCapturarCPU(String[][] tab) {
        // Primero buscar captura
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (tab[i][j].equals("O")) {
                    if (i + 2 < 6 && j + 2 < 6 && tab[i + 1][j + 1].equals("X") && tab[i + 2][j + 2].equals(".")) {
                        tab[i + 2][j + 2] = "O";
                        tab[i + 1][j + 1] = ".";
                        tab[i][j] = ".";
                        return true;
                    }
                    if (i + 2 < 6 && j - 2 >= 0 && tab[i + 1][j - 1].equals("X") && tab[i + 2][j - 2].equals(".")) {
                        tab[i + 2][j - 2] = "O";
                        tab[i + 1][j - 1] = ".";
                        tab[i][j] = ".";
                        return true;
                    }
                }
            }
        }
        // Si no capturo, mover simple
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (tab[i][j].equals("O")) {
                    if (i + 1 < 6 && j + 1 < 6 && tab[i + 1][j + 1].equals(".")) {
                        tab[i + 1][j + 1] = "O";
                        tab[i][j] = ".";
                        return true;
                    }
                    if (i + 1 < 6 && j - 1 >= 0 && tab[i + 1][j - 1].equals(".")) {
                        tab[i + 1][j - 1] = "O";
                        tab[i][j] = ".";
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void Damas() throws IOException {
        String[][] tab = new String[6][6];
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                tab[i][j] = ".";
            }
        }
        for (int i = 4; i <= 5; i++) {
            for (int j = 0; j < 6; j++) {
                if ((i + j) % 2 == 0) tab[i][j] = "X";
            }
        }
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j < 6; j++) {
                if ((i + j) % 2 == 0) tab[i][j] = "O";
            }
        }

        int turno = 1;
        int ganador = 0;

        while (ganador == 0) {
            System.out.println();
            System.out.print("  ");
            for (int j = 1; j <= 6; j++) System.out.print(j + " ");
            System.out.println();
            for (int i = 0; i < 6; i++) {
                System.out.print((i + 1) + " ");
                for (int j = 0; j < 6; j++) {
                    System.out.print(tab[i][j] + " ");
                }
                System.out.println();
            }

            if (ContarPiezas(tab, "X") == 0) {
                ganador = 2;
            } else if (ContarPiezas(tab, "O") == 0) {
                ganador = 1;
            }

            if (ganador == 0) {
                if (turno == 1) {
                    System.out.println("Turno: X (jugador)");
                    int fi = UtilidadesCap3.LeerEnteroSeguro("Fila origen (1-6, 0=rendirse)");
                    if (fi == 0) {
                        System.out.println("Partida finalizada por el jugador.");
                        return;
                    }
                    int ci = UtilidadesCap3.LeerEnteroSeguro("Col origen (1-6)");
                    int ff = UtilidadesCap3.LeerEnteroSeguro("Fila destino (1-6)");
                    int cf = UtilidadesCap3.LeerEnteroSeguro("Col destino (1-6)");

                    boolean movValido = false;
                    if (fi >= 1 && fi <= 6 && ci >= 1 && ci <= 6 && ff >= 1 && ff <= 6 && cf >= 1 && cf <= 6) {
                        int fi0 = fi - 1, ci0 = ci - 1, ff0 = ff - 1, cf0 = cf - 1;
                        if (tab[fi0][ci0].equals("X") && tab[ff0][cf0].equals(".")) {
                            if (ff0 == fi0 - 1 && (cf0 == ci0 - 1 || cf0 == ci0 + 1)) {
                                movValido = true;
                            } else if (ff0 == fi0 - 2 && (cf0 == ci0 - 2 || cf0 == ci0 + 2)) {
                                int medioF = (fi0 + ff0) / 2;
                                int medioC = (ci0 + cf0) / 2;
                                if (tab[medioF][medioC].equals("O")) {
                                    movValido = true;
                                    tab[medioF][medioC] = ".";
                                }
                            }
                        }
                    }

                    if (movValido) {
                        tab[ff - 1][cf - 1] = "X";
                        tab[fi - 1][ci - 1] = ".";
                        turno = 2;
                    } else {
                        System.out.println("Movimiento invalido.");
                    }
                } else {
                    System.out.println("Turno: O (CPU)...");
                    if (MoverOCapturarCPU(tab)) {
                        turno = 1;
                    } else {
                        ganador = 1; // CPU sin movimientos: gana jugador
                    }
                }
            }
        }

        System.out.println((ganador == 1) ? "GANASTE (X)!" : "Gano la CPU (O).");
    }

    // =========================================================================
    // JUEGO 5: MEMORIA (ADIVINA LA POSICION) 5x5
    // =========================================================================

    private static void ImprimirMatriz5x5(String[][] m) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void Memoria() throws IOException {
        String[][] original = new String[5][5];
        String[][] visible = new String[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                original[i][j] = ".";
                visible[i][j] = ".";
            }
        }

        String letras = "ABCDE";
        int k = 0;
        while (k < 5) {
            int f = ALEATORIO.nextInt(5);
            int c = ALEATORIO.nextInt(5);
            if (original[f][c].equals(".")) {
                original[f][c] = String.valueOf(letras.charAt(k));
                k++;
            }
        }

        System.out.println();
        System.out.println("Memoriza las posiciones de A, B, C, D, E:");
        ImprimirMatriz5x5(original);
        UtilidadesCap3.Dialogo("Presiona ENTER cuando hayas memorizado...");

        int aciertos = 0;
        int intentos = 0;

        while (aciertos < 5 && intentos < 10) {
            System.out.println();
            System.out.println("Intento " + (intentos + 1) + "/10 - Aciertos: " + aciertos + "/5");
            ImprimirMatriz5x5(visible);

            String letraBuscada = LeerTextoSeguro("Que letra (A-E)").toUpperCase();
            int fila = UtilidadesCap3.LeerEnteroSeguro("Fila (1-5)");
            int col = UtilidadesCap3.LeerEnteroSeguro("Col (1-5)");

            if (fila >= 1 && fila <= 5 && col >= 1 && col <= 5) {
                int f = fila - 1, c = col - 1;
                if (!visible[f][c].equals(".")) {
                    System.out.println("Esa posicion ya fue descubierta.");
                } else {
                    intentos++;
                    if (original[f][c].equals(letraBuscada)) {
                        System.out.println("CORRECTO!");
                        visible[f][c] = letraBuscada;
                        aciertos++;
                    } else {
                        System.out.println("FALLASTE. En esa posicion habia '" + original[f][c] + "'.");
                    }
                }
            } else {
                System.out.println("Posicion invalida.");
            }
        }

        if (aciertos == 5) {
            System.out.println("GANASTE! Encontraste las 5 letras.");
        } else {
            System.out.println("GAME OVER. Solo acertaste " + aciertos + " de 5.");
        }
    }

    // =========================================================================
    // JUEGO 6: LABERINTO 10x10
    // =========================================================================

    public static void Laberinto() throws IOException {
        int[][] lab = new int[10][10];

        // Paredes horizontales (indices 0..9 equivalentes a 1..10)
        for (int j = 0; j < 8; j++) lab[2][j] = 1;
        for (int j = 2; j < 10; j++) lab[5][j] = 1;
        // Paredes verticales
        for (int i = 0; i < 6; i++) lab[i][7] = 1;
        for (int i = 3; i < 10; i++) lab[i][2] = 1;

        // Compuertas de accesibilidad para asegurar camino desde [1,1] hasta S [10,10]
        lab[2][1] = 0;
        lab[7][2] = 0;

        // Asegurar entrada y salida libres
        lab[0][0] = 0;
        lab[9][9] = 0;

        int fila = 0;
        int col = 0;
        int salidaF = 9;
        int salidaC = 9;
        int pasos = 0;
        int juegoActivo = 1;

        while (juegoActivo == 1) {
            System.out.println();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (i == fila && j == col) System.out.print("@ ");
                    else if (i == salidaF && j == salidaC) System.out.print("S ");
                    else if (lab[i][j] == 1) System.out.print("# ");
                    else System.out.print(". ");
                }
                System.out.println();
            }

            System.out.println("Pasos: " + pasos + " | @=tu | S=salida | #=pared");
            System.out.println("W=arriba S=abajo A=izq D=der Q=salir");
            String tecla = LeerTextoSeguro("Movimiento").toLowerCase();

            if (tecla.equals("q")) {
                juegoActivo = 0;
            } else {
                boolean movio = false;
                if (tecla.equals("w") && fila > 0 && lab[fila - 1][col] != 1) {
                    fila--; pasos++; movio = true;
                } else if (tecla.equals("s") && fila < 9 && lab[fila + 1][col] != 1) {
                    fila++; pasos++; movio = true;
                } else if (tecla.equals("a") && col > 0 && lab[fila][col - 1] != 1) {
                    col--; pasos++; movio = true;
                } else if (tecla.equals("d") && col < 9 && lab[fila][col + 1] != 1) {
                    col++; pasos++; movio = true;
                } else {
                    System.out.println("Movimiento bloqueado.");
                }

                if (movio && fila == salidaF && col == salidaC) {
                    System.out.println("FELICIDADES! Llegaste a la salida en " + pasos + " pasos.");
                    juegoActivo = 0;
                }
            }
        }
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    public static void MenuJuegosMatrices() throws IOException {
        String[] datosMenu = {
            "1. Tres en Raya (Tic-Tac-Toe) 3x3",
            "2. Buscaminas simplificado 8x8",
            "3. Serpiente (Snake) 10x10",
            "4. Damas simplificado 6x6",
            "5. Memoria (Adivina la posicion) 5x5",
            "6. Laberinto 10x10",
            "0. Salir"
        };

        String opcion = "0";
        String membrete = "==========================================\n"
                        + "   6 JUEGOS CON MATRICES EN CONSOLA\n"
                        + "   Fecha: " + UtilidadesCap3.Fecha() + " | Matricula: 2261330032\n"
                        + "==========================================";

        do {
            opcion = UtilidadesCap3.DesplegarMenu(membrete, datosMenu);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!UtilidadesCap3.EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1": TresEnRaya(); break;
                    case "2": Buscaminas(); break;
                    case "3": Serpiente(); break;
                    case "4": Damas(); break;
                    case "5": Memoria(); break;
                    case "6": Laberinto(); break;
                    case "0": System.out.println("Saliendo..."); break;
                    default:  System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        MenuJuegosMatrices();
    }
}
