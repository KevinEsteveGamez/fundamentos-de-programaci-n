import java.io.IOException;

/**
 * Proyecto: a2261330032_tarea17_cadenas
 * Archivo: MatricesCadenasAvanzado_v2.java
 * Tarea 17 (Complemento Parte 2): Implementacion del algoritmo
 * MatricesCadenasAvanzado_v2 en Java reutilizando UtilidadesCap3 (Cap. 3),
 * las operaciones base de MatricesCadenas20x20 (opciones 1-20) y el modelo
 * de sistema de menu del Capitulo 4 (do-while + switch).
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class MatricesCadenasAvanzado_v2 {

    private static final int TAM = 20;

    // =========================================================================
    // AUXILIARES COMPARTIDOS PARA EVITAR DUPLICACION
    // =========================================================================

    private static String LeerTextoSeguro(String etiqueta) throws IOException {
        String entrada = UtilidadesCap3.Leer(etiqueta);
        return (entrada == null) ? "" : entrada;
    }

    private static String RepetirCaracter(char ch, int cantidad) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cantidad; i++) {
            sb.append(ch);
        }
        return sb.toString();
    }

    private static int RecopilarFrecuencias(String[][] m, String[] unicas, int[] frec) {
        int distintos = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                String palabra = m[i][j];
                if (!palabra.isEmpty()) {
                    int pos = -1;
                    for (int k = 0; k < distintos; k++) {
                        if (unicas[k].equals(palabra)) {
                            pos = k;
                            break;
                        }
                    }
                    if (pos >= 0) {
                        frec[pos]++;
                    } else {
                        unicas[distintos] = palabra;
                        frec[distintos] = 1;
                        distintos++;
                    }
                }
            }
        }
        return distintos;
    }

    // =========================================================================
    // 21. BUSQUEDA CON COMODINES (* y ?) - PROGRAMACION DINAMICA
    // =========================================================================

    public static boolean coincideComodin(String texto, String patron) {
        int lt = texto.length();
        int lp = patron.length();
        boolean[][] dp = new boolean[lt + 1][lp + 1];

        dp[0][0] = true;
        for (int j = 1; j <= lp; j++) {
            if (patron.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            } else {
                dp[0][j] = false;
            }
        }

        for (int i = 1; i <= lt; i++) {
            for (int j = 1; j <= lp; j++) {
                char cPatron = patron.charAt(j - 1);
                char cTexto = texto.charAt(i - 1);
                if (cPatron == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (cPatron == '?' || cPatron == cTexto) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = false;
                }
            }
        }
        return dp[lt][lp];
    }

    public static void BusquedaComodines(String[][] m) throws IOException {
        String patron = LeerTextoSeguro("Patron (use * y ?)");
        int cont = 0;
        System.out.println("Coincidencias:");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (!m[i][j].isEmpty() && coincideComodin(m[i][j].toLowerCase(), patron.toLowerCase())) {
                    System.out.println("  [" + (i + 1) + "," + (j + 1) + "] = " + m[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

    // =========================================================================
    // 22. BUSQUEDA CON REGEX SIMPLIFICADO (^ $ . * + ? \d \w)
    // =========================================================================

    public static boolean esDigito(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean esLetraNum(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || esDigito(c);
    }

    public static boolean matchChar(char car, char pat) {
        if (pat == '.') {
            return true;
        } else if (pat == 'd') {
            return esDigito(car);
        } else if (pat == 'w') {
            return esLetraNum(car);
        }
        return car == pat;
    }

    public static boolean coincideRegex(String texto, String patron) {
        int lt = texto.length();
        int lp = patron.length();
        int i = 0;
        int j = 0;
        boolean ancladoFin = false;
        boolean ok = true;

        if (lp > 0 && patron.charAt(0) == '^') {
            j = 1;
        }
        if (lp > j && patron.charAt(lp - 1) == '$') {
            ancladoFin = true;
            lp--;
        }

        while (j < lp && ok) {
            char c = patron.charAt(j);
            // Detectar secuencia \d o \w
            if (c == '\\' && j + 1 < lp) {
                j++;
                c = patron.charAt(j);
            }

            char cSig = (j + 1 < lp) ? patron.charAt(j + 1) : '\0';
            boolean cuant = (cSig == '*' || cSig == '+' || cSig == '?');

            if (cuant) {
                if (cSig == '*') {
                    while (i < lt && matchChar(texto.charAt(i), c)) {
                        i++;
                    }
                } else if (cSig == '+') {
                    if (i >= lt || !matchChar(texto.charAt(i), c)) {
                        ok = false;
                    } else {
                        while (i < lt && matchChar(texto.charAt(i), c)) {
                            i++;
                        }
                    }
                } else {
                    // ? = 0 o 1 repeticion
                    if (i < lt && matchChar(texto.charAt(i), c)) {
                        i++;
                    }
                }
                j += 2; // consumir caracter + cuantificador
            } else {
                if (i >= lt) {
                    ok = false;
                } else if (matchChar(texto.charAt(i), c)) {
                    i++;
                    j++;
                } else {
                    ok = false;
                }
            }
        }

        if (ok && ancladoFin && i < lt) {
            ok = false;
        }
        return ok;
    }

    public static void BusquedaRegexSimple(String[][] m) throws IOException {
        String patron = LeerTextoSeguro("Patron regex (^ $ . * + ? \\d \\w)");
        int cont = 0;
        System.out.println("Coincidencias:");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (!m[i][j].isEmpty() && coincideRegex(m[i][j], patron)) {
                    System.out.println("  [" + (i + 1) + "," + (j + 1) + "] = " + m[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

    // =========================================================================
    // 23-25. ANALISIS ESTADISTICO DE PALABRAS Y LETRAS
    // =========================================================================

    public static void ContarPalabrasDistintas(String[][] m) {
        String[] unicas = new String[TAM * TAM];
        int[] frec = new int[TAM * TAM];
        int distintos = RecopilarFrecuencias(m, unicas, frec);

        int total = 0;
        for (int k = 0; k < distintos; k++) {
            total += frec[k];
        }

        System.out.println("Total celdas con texto: " + total);
        System.out.println("Palabras distintas: " + distintos);
        System.out.println();
        System.out.println("Listado:");
        for (int k = 0; k < distintos; k++) {
            System.out.println("  " + (k + 1) + ". " + unicas[k]);
        }
    }

    public static void HistogramaFrecuencias(String[][] m) {
        String[] ordenadas = new String[TAM * TAM];
        int[] ordenadasF = new int[TAM * TAM];
        int distintos = RecopilarFrecuencias(m, ordenadas, ordenadasF);

        // Ordenamiento burbuja descendente por frecuencia
        for (int a = 0; a < distintos - 1; a++) {
            for (int b = 0; b < distintos - 1 - a; b++) {
                if (ordenadasF[b] < ordenadasF[b + 1]) {
                    String tempPal = ordenadas[b];
                    ordenadas[b] = ordenadas[b + 1];
                    ordenadas[b + 1] = tempPal;

                    int tempF = ordenadasF[b];
                    ordenadasF[b] = ordenadasF[b + 1];
                    ordenadasF[b + 1] = tempF;
                }
            }
        }

        int maxF = (distintos > 0) ? ordenadasF[0] : 0;
        System.out.println();
        System.out.println("===== HISTOGRAMA DE FRECUENCIAS =====");
        for (int k = 0; k < distintos; k++) {
            int tamBarra = (maxF > 0) ? (ordenadasF[k] * 40) / maxF : 0;
            String barra = RepetirCaracter('#', tamBarra);
            System.out.println(UtilidadesCap3.RellenarEspacios(ordenadas[k] + " (" + ordenadasF[k] + "):", 18) + barra);
        }
        System.out.println();
        System.out.println("Total distintos: " + distintos);
    }

    public static void FrecuenciaLetras(String[][] m) {
        int[] freq = new int[26];
        int[] ordenIdx = new int[26];
        for (int k = 0; k < 26; k++) {
            ordenIdx[k] = k;
        }

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                String pal = m[i][j];
                for (int k = 0; k < pal.length(); k++) {
                    char letra = Character.toLowerCase(pal.charAt(k));
                    if (letra >= 'a' && letra <= 'z') {
                        freq[letra - 'a']++;
                    }
                }
            }
        }

        // Ordenar indices por frecuencia descendente
        for (int a = 0; a < 25; a++) {
            for (int b = 0; b < 25 - a; b++) {
                if (freq[ordenIdx[b]] < freq[ordenIdx[b + 1]]) {
                    int temp = ordenIdx[b];
                    ordenIdx[b] = ordenIdx[b + 1];
                    ordenIdx[b + 1] = temp;
                }
            }
        }

        int maxF = freq[ordenIdx[0]];
        System.out.println();
        System.out.println("===== FRECUENCIA DE LETRAS =====");
        for (int k = 0; k < 26; k++) {
            int idx = ordenIdx[k];
            if (freq[idx] > 0) {
                int tamBarra = (maxF > 0) ? (freq[idx] * 40) / maxF : 0;
                char letra = (char) ('a' + idx);
                System.out.println(UtilidadesCap3.RellenarEspacios(letra + " (" + freq[idx] + "):", 10) + RepetirCaracter('*', tamBarra));
            }
        }
    }

    // =========================================================================
    // 26-27. COMPARACION ENTRE MATRICES M Y N
    // =========================================================================

    public static void CompararMatrices(String[][] m, String[][] n) {
        int iguales = 0;
        int diferentes = 0;
        int vaciasM = 0;
        int vaciasN = 0;
        boolean sonIguales = true;

        System.out.println();
        System.out.println("===== COMPARACION M vs N =====");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (m[i][j].isEmpty()) vaciasM++;
                if (n[i][j].isEmpty()) vaciasN++;
                if (m[i][j].equals(n[i][j])) {
                    if (!m[i][j].isEmpty()) {
                        iguales++;
                    }
                } else {
                    diferentes++;
                    sonIguales = false;
                    System.out.println("  Dif [" + (i + 1) + "," + (j + 1) + "]: M='" + m[i][j] + "' vs N='" + n[i][j] + "'");
                }
            }
        }

        System.out.println();
        System.out.println("----- RESULTADOS -----");
        System.out.println("Celdas iguales (no vacias): " + iguales);
        System.out.println("Celdas diferentes:          " + diferentes);
        System.out.println("Vacias en M:                " + vaciasM);
        System.out.println("Vacias en N:                " + vaciasN);
        System.out.println();
        System.out.println(sonIguales ? "RESULTADO: M y N son IDENTICAS." : "RESULTADO: M y N son DIFERENTES.");
    }

    public static void MapaDiferencias(String[][] m, String[][] n) {
        System.out.println();
        System.out.println("===== MAPA DE DIFERENCIAS ( . = igual | X = difiere ) =====");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                System.out.print(m[i][j].equals(n[i][j]) ? " . " : " X ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    public static void MenuAvanzadoCadenas(String[][] m, String[][] n, String[][] t) throws IOException {
        String[] datosMenu = {
            "--- BASICAS ---",
            "1. Llenar M manualmente",
            "2. Llenar M con palabras aleatorias",
            "3. Llenar N con palabras aleatorias",
            "4. Mostrar M",
            "5. Mostrar N",
            "6. Buscar palabra exacta",
            "7. Contar ocurrencias",
            "8. Reemplazar palabra",
            "9. Mostrar mas larga / mas corta",
            "10. Contar vacias / llenas",
            "11. Transpuesta de M",
            "12. Concatenar toda M",
            "13. Buscar palindromos",
            "14. Ordenar filas de M",
            "15. Ordenar toda M",
            "16. Contar vocales y consonantes",
            "17. Convertir a MAYUSCULAS",
            "18. Convertir a minusculas",
            "19. Invertir palabras",
            "20. Filtrar por longitud minima",
            "--- AVANZADAS ---",
            "21. Busqueda con comodines (* y ?)",
            "22. Busqueda con patron regex simplificado",
            "23. Contar palabras distintas en M",
            "24. Histograma de frecuencias de palabras",
            "25. Frecuencia de letras en M",
            "26. Comparar M y N (igualdad y diferencias)",
            "27. Mapa visual de diferencias M vs N",
            "0. Salir"
        };

        String opcion = "0";
        String membrete = "===== MATRICES DE CADENAS AVANZADO v2 =====\n"
                        + "Fecha: " + UtilidadesCap3.Fecha() + " | Matricula: 2261330032\n"
                        + "-------------------------------------------";

        do {
            opcion = UtilidadesCap3.DesplegarMenu(membrete, datosMenu);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!UtilidadesCap3.EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1":  MatricesCadenas20x20.LlenarManual(m); break;
                    case "2":  MatricesCadenas20x20.LlenarAleatorio(m); break;
                    case "3":  MatricesCadenas20x20.LlenarAleatorio(n); break;
                    case "4":  MatricesCadenas20x20.MostrarMatrizCad(m, "M"); break;
                    case "5":  MatricesCadenas20x20.MostrarMatrizCad(n, "N"); break;
                    case "6":  MatricesCadenas20x20.BuscarPalabra(m); break;
                    case "7":  MatricesCadenas20x20.ContarOcurrencias(m); break;
                    case "8":  MatricesCadenas20x20.ReemplazarPalabra(m); break;
                    case "9":  MatricesCadenas20x20.PalabraMasLargaCorta(m); break;
                    case "10": MatricesCadenas20x20.ContarVacias(m); break;
                    case "11": MatricesCadenas20x20.TranspuestaCad(m, t); break;
                    case "12": MatricesCadenas20x20.ConcatenarTodo(m); break;
                    case "13": MatricesCadenas20x20.BuscarPalindromos(m); break;
                    case "14": MatricesCadenas20x20.OrdenarFilas(m); break;
                    case "15": MatricesCadenas20x20.OrdenarToda(m); break;
                    case "16": MatricesCadenas20x20.ContarVocalesConsonantes(m); break;
                    case "17": MatricesCadenas20x20.ConvertirMayusculas(m); break;
                    case "18": MatricesCadenas20x20.ConvertirMinusculas(m); break;
                    case "19": MatricesCadenas20x20.InvertirPalabras(m); break;
                    case "20": MatricesCadenas20x20.FiltrarPorLongitud(m); break;
                    case "21": BusquedaComodines(m); break;
                    case "22": BusquedaRegexSimple(m); break;
                    case "23": ContarPalabrasDistintas(m); break;
                    case "24": HistogramaFrecuencias(m); break;
                    case "25": FrecuenciaLetras(m); break;
                    case "26": CompararMatrices(m, n); break;
                    case "27": MapaDiferencias(m, n); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        String[][] m = new String[TAM][TAM];
        String[][] n = new String[TAM][TAM];
        String[][] t = new String[TAM][TAM];
        MatricesCadenas20x20.InicializarMatriz(m);
        MatricesCadenas20x20.InicializarMatriz(n);
        MenuAvanzadoCadenas(m, n, t);
    }
}
