import java.io.IOException;
import java.util.Random;

/**
 * Proyecto: a2261330032_tarea17_cadenas
 * Archivo: MatricesCadenas20x20.java
 * Tarea 17: Implementacion del algoritmo MatricesCadenas20x20 en Java integrando
 * las funciones transversales del Capitulo 3 (UtilidadesCap3) y el modelo de
 * sistema de menu del Capitulo 4 (do-while + switch).
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class MatricesCadenas20x20 {

    private static final int TAM = 20;
    private static final Random ALEATORIO = new Random();

    // =========================================================================
    // AUXILIARES COMPARTIDOS (EVITAN DUPLICACION Y EVITAN NULLS)
    // =========================================================================

    private static String LeerTextoSeguro(String etiqueta) throws IOException {
        String entrada = UtilidadesCap3.Leer(etiqueta);
        return (entrada == null) ? "" : entrada;
    }

    private static void OrdenarBurbuja(String[] arreglo) {
        int n = arreglo.length;
        for (int j = 0; j < n - 1; j++) {
            for (int k = 0; k < n - 1 - j; k++) {
                if (arreglo[k].compareTo(arreglo[k + 1]) > 0) {
                    String temp = arreglo[k];
                    arreglo[k] = arreglo[k + 1];
                    arreglo[k + 1] = temp;
                }
            }
        }
    }

    // =========================================================================
    // SUBPROCESOS DE MANEJO DE MATRIZ DE CADENAS (BASE JAVA 0..19)
    // =========================================================================

    public static void InicializarMatriz(String[][] m) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = "";
            }
        }
    }

    public static void LlenarManual(String[][] m) throws IOException {
        System.out.println("Ingrese las palabras (Enter para dejar vacio):");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = LeerTextoSeguro("M[" + (i + 1) + "," + (j + 1) + "]");
            }
        }
        System.out.println("Matriz llenada.");
    }

    public static void LlenarAleatorio(String[][] m) {
        String[] palabras = {
            "sol", "luna", "mar", "cielo", "arbol",
            "reconocer", "oso", "radar", "computadora", "libro",
            "nube", "fuego", "anilina", "programa", "a"
        };
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                int idx = ALEATORIO.nextInt(palabras.length);
                m[i][j] = palabras[idx];
            }
        }
        System.out.println("Matriz llenada con palabras aleatorias.");
    }

    public static void MostrarMatrizCad(String[][] m, String nombre) {
        System.out.println();
        System.out.println("===== MATRIZ " + nombre + " =====");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                String celda = (m[i][j] == null) ? "" : m[i][j];
                if (celda.length() >= 12) {
                    System.out.print(celda + " ");
                } else {
                    System.out.print(UtilidadesCap3.RellenarEspacios(celda, 12));
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void BuscarPalabra(String[][] m) throws IOException {
        String buscada = LeerTextoSeguro("Palabra a buscar");
        boolean encontrada = false;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (m[i][j].equals(buscada)) {
                    System.out.println("Encontrada en [" + (i + 1) + "," + (j + 1) + "]");
                    encontrada = true;
                }
            }
        }
        if (!encontrada) {
            System.out.println("Palabra no encontrada.");
        }
    }

    public static void ContarOcurrencias(String[][] m) throws IOException {
        String buscada = LeerTextoSeguro("Palabra a contar");
        int cont = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (m[i][j].equals(buscada)) {
                    cont++;
                }
            }
        }
        System.out.println("Ocurrencias de '" + buscada + "': " + cont);
    }

    public static void ReemplazarPalabra(String[][] m) throws IOException {
        String vieja = LeerTextoSeguro("Palabra a reemplazar");
        String nueva = LeerTextoSeguro("Nueva palabra");
        int cont = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (m[i][j].equals(vieja)) {
                    m[i][j] = nueva;
                    cont++;
                }
            }
        }
        System.out.println("Reemplazos realizados: " + cont);
    }

    public static void PalabraMasLargaCorta(String[][] m) {
        int lenMax = 0;
        int lenMin = Integer.MAX_VALUE;
        String masLarga = "";
        String masCorta = "";
        int posMaxF = -1, posMaxC = -1;
        int posMinF = -1, posMinC = -1;

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (!m[i][j].isEmpty()) {
                    int len = m[i][j].length();
                    if (len > lenMax) {
                        lenMax = len;
                        masLarga = m[i][j];
                        posMaxF = i;
                        posMaxC = j;
                    }
                    if (len < lenMin) {
                        lenMin = len;
                        masCorta = m[i][j];
                        posMinF = i;
                        posMinC = j;
                    }
                }
            }
        }

        if (posMaxF == -1) {
            System.out.println("No hay palabras no vacias en la matriz.");
        } else {
            System.out.println("Mas larga: '" + masLarga + "' (" + lenMax + " chars) en [" + (posMaxF + 1) + "," + (posMaxC + 1) + "]");
            System.out.println("Mas corta: '" + masCorta + "' (" + lenMin + " chars) en [" + (posMinF + 1) + "," + (posMinC + 1) + "]");
        }
    }

    public static void ContarVacias(String[][] m) {
        int vacias = 0;
        int llenas = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (m[i][j].isEmpty()) {
                    vacias++;
                } else {
                    llenas++;
                }
            }
        }
        System.out.println("Vacias: " + vacias + " | Llenas: " + llenas);
    }

    public static void TranspuestaCad(String[][] m, String[][] t) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                t[i][j] = m[j][i];
            }
        }
        System.out.println("Transpuesta generada.");
        MostrarMatrizCad(t, "M^T");
    }

    public static void ConcatenarTodo(String[][] m) {
        StringBuilder cadenaFinal = new StringBuilder();
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (!m[i][j].isEmpty()) {
                    cadenaFinal.append(m[i][j]).append(" ");
                }
            }
        }
        String resultado = cadenaFinal.toString();
        System.out.println("Cadena concatenada:");
        System.out.println(resultado);
        System.out.println("Longitud total: " + resultado.length());
    }

    public static boolean esPalindromo(String palabra) {
        int len = palabra.length();
        if (len < 2) {
            return false;
        }
        for (int i = 0; i < len / 2; i++) {
            if (palabra.charAt(i) != palabra.charAt(len - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    public static void BuscarPalindromos(String[][] m) {
        int cont = 0;
        System.out.println("Palindromos encontrados:");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (!m[i][j].isEmpty() && esPalindromo(m[i][j])) {
                    System.out.println("  [" + (i + 1) + "," + (j + 1) + "] = " + m[i][j]);
                    cont++;
                }
            }
        }
        System.out.println("Total: " + cont);
    }

    public static void OrdenarFilas(String[][] m) {
        for (int i = 0; i < TAM; i++) {
            OrdenarBurbuja(m[i]);
        }
        System.out.println("Filas ordenadas alfabeticamente.");
        MostrarMatrizCad(m, "M ordenada por filas");
    }

    public static void OrdenarToda(String[][] m) {
        String[] vector = new String[TAM * TAM];
        int idx = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                vector[idx++] = m[i][j];
            }
        }

        OrdenarBurbuja(vector);

        idx = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = vector[idx++];
            }
        }
        System.out.println("Matriz ordenada globalmente.");
        MostrarMatrizCad(m, "M ordenada global");
    }

    public static void ContarVocalesConsonantes(String[][] m) {
        int vocales = 0;
        int consonantes = 0;
        String vocalesStr = "aeiouAEIOU";

        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                int len = m[i][j].length();
                for (int k = 0; k < len; k++) {
                    char letra = m[i][j].charAt(k);
                    if ((letra >= 'a' && letra <= 'z') || (letra >= 'A' && letra <= 'Z')) {
                        if (vocalesStr.indexOf(letra) >= 0) {
                            vocales++;
                        } else {
                            consonantes++;
                        }
                    }
                }
            }
        }
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
    }

    public static void ConvertirMayusculas(String[][] m) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = m[i][j].toUpperCase();
            }
        }
        System.out.println("Convertido a MAYUSCULAS.");
        MostrarMatrizCad(m, "M mayusculas");
    }

    public static void ConvertirMinusculas(String[][] m) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                m[i][j] = m[i][j].toLowerCase();
            }
        }
        System.out.println("Convertido a minusculas.");
        MostrarMatrizCad(m, "M minusculas");
    }

    public static void InvertirPalabras(String[][] m) {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                String orig = m[i][j];
                StringBuilder invertida = new StringBuilder();
                for (int k = orig.length() - 1; k >= 0; k--) {
                    invertida.append(orig.charAt(k));
                }
                m[i][j] = invertida.toString();
            }
        }
        System.out.println("Palabras invertidas.");
        MostrarMatrizCad(m, "M invertida");
    }

    public static void FiltrarPorLongitud(String[][] m) throws IOException {
        int minLen = UtilidadesCap3.LeerEnteroSeguro("Longitud minima a conservar");
        int eliminadas = 0;
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (!m[i][j].isEmpty() && m[i][j].length() < minLen) {
                    m[i][j] = "";
                    eliminadas++;
                }
            }
        }
        System.out.println("Palabras eliminadas: " + eliminadas);
        MostrarMatrizCad(m, "M filtrada");
    }

    // =========================================================================
    // SISTEMA DE MENU BASADO EN EL MODELO DEL CAPITULO 4 (do-while + switch)
    // =========================================================================

    public static void MenuMatricesCadenas(String[][] m, String[][] t) throws IOException {
        String[] datosMenu = {
            "1. Llenar matriz manualmente",
            "2. Llenar con palabras aleatorias",
            "3. Mostrar matriz",
            "4. Buscar una palabra (posicion)",
            "5. Contar ocurrencias de una palabra",
            "6. Reemplazar palabra por otra",
            "7. Mostrar la palabra mas larga y mas corta",
            "8. Contar cuantas celdas estan vacias",
            "9. Transpuesta de la matriz",
            "10. Concatenar toda la matriz en una cadena",
            "11. Buscar palindromos en la matriz",
            "12. Ordenar cada fila alfabeticamente",
            "13. Ordenar toda la matriz alfabeticamente",
            "14. Contar vocales y consonantes totales",
            "15. Convertir todo a MAYUSCULAS",
            "16. Convertir todo a minusculas",
            "17. Invertir cada palabra",
            "18. Filtrar palabras por longitud minima",
            "0. Salir"
        };

        String opcion = "0";
        String membrete = "===== MATRICES DE CADENAS 20x20 =====\n"
                        + "Fecha: " + UtilidadesCap3.Fecha() + " | Matricula: 2261330032\n"
                        + "-------------------------------------";

        do {
            opcion = UtilidadesCap3.DesplegarMenu(membrete, datosMenu);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else if (!UtilidadesCap3.EvaluarNumerico(opcion, 1)) {
                System.out.println("opcion incorrecta (debe ingresar un numero entero)");
            } else {
                switch (opcion) {
                    case "1":  LlenarManual(m); break;
                    case "2":  LlenarAleatorio(m); break;
                    case "3":  MostrarMatrizCad(m, "M"); break;
                    case "4":  BuscarPalabra(m); break;
                    case "5":  ContarOcurrencias(m); break;
                    case "6":  ReemplazarPalabra(m); break;
                    case "7":  PalabraMasLargaCorta(m); break;
                    case "8":  ContarVacias(m); break;
                    case "9":  TranspuestaCad(m, t); break;
                    case "10": ConcatenarTodo(m); break;
                    case "11": BuscarPalindromos(m); break;
                    case "12": OrdenarFilas(m); break;
                    case "13": OrdenarToda(m); break;
                    case "14": ContarVocalesConsonantes(m); break;
                    case "15": ConvertirMayusculas(m); break;
                    case "16": ConvertirMinusculas(m); break;
                    case "17": InvertirPalabras(m); break;
                    case "18": FiltrarPorLongitud(m); break;
                    case "0":  System.out.println("Saliendo..."); break;
                    default:   System.out.println("No existe esta opcion "); break;
                }
            }
        } while (opcion == null || opcion.compareTo("0") != 0);
    }

    public static void main(String[] args) throws IOException {
        String[][] m = new String[TAM][TAM];
        String[][] t = new String[TAM][TAM];
        InicializarMatriz(m);
        MenuMatricesCadenas(m, t);
    }
}
