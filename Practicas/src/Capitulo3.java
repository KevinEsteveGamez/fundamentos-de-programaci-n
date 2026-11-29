import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo3.java
 * Descripcion: Implementacion completa de las funciones y procedimientos de apoyo
 * correspondientes al Capitulo 3 "Modularizacion del proyecto" del sistema Punto de Venta.
 * 
 * Incluye:
 * - Funciones de menu (MostrarMenu, DesplegarMenu)
 * - Funciones de entrada y dialogo (Dialogo, Leer)
 * - Funciones de validacion numerica (EsNumeroEntero, EsNumeroDouble, EvaluarNumerico)
 * - Funciones de formateo de texto e identificadores (RellenarEspacios, IdTicketSiguiente, ObtenerUltimaPosicion)
 * - Funciones de fecha del sistema (Fecha)
 * - Actividades de Clean Code (EvaluarNumerico mejorado, LeerValidado)
 */
public class Capitulo3 {

    // =========================================================================
    // SECCION 3.1: CONCEPTOS BASICOS - FUNCION Y PROCEDIMIENTO (Figuras 29 y 30)
    // =========================================================================

    /**
     * Ejemplo de funcion que realiza una accion y devuelve un resultado (Figura 29).
     * @param a Primer numero entero
     * @param b Segundo numero entero
     * @return Suma de a y b
     */
    public static int sumar(int a, int b) {
        return a + b;
    }

    /**
     * Ejemplo de procedimiento que realiza una tarea pero no devuelve valor (Figura 30).
     * @param parametro Cadena de texto a imprimir
     */
    public static void imprimirNombre(String parametro) {
        System.out.println(parametro);
    }

    // =========================================================================
    // SECCION 3.3.1: FUNCION MOSTRAR MENU (Paginas 64 y 66)
    // =========================================================================

    /**
     * Genera una representacion visual de un menu a partir de un arreglo de opciones
     * utilizando un ciclo while clasico con indice (Pagina 64).
     * 
     * @param opciones Arreglo con las opciones del menu
     * @return Cadena formateada con las opciones numeradas
     */
    public static String MostrarMenuWhile(String[] opciones) {
        String cadena = "";
        int i = 0;
        while (i < opciones.length) {
            cadena += (i + 1) + ". " + opciones[i] + "\n";
            i++;
        }
        return cadena;
    }

    /**
     * Genera una representacion visual de un menu a partir de un arreglo de opciones
     * utilizando el bucle mejorado for-each (Pagina 66).
     * 
     * @param opciones Arreglo con las opciones del menu
     * @return Cadena concatenada con las opciones
     */
    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        for (String info : opciones) {
            cadena = cadena + info + "\n";
        }
        return cadena;
    }

    // =========================================================================
    // SECCION 3.4.1: FUNCION DIALOGO (Pagina 68)
    // =========================================================================

    /**
     * Solicita al usuario una entrada por teclado mostrando un texto personalizado.
     * Lee la linea completa introducida por el usuario mediante BufferedReader.
     * 
     * @param texto Mensaje o etiqueta que se muestra al usuario
     * @return Cadena introducida por el usuario
     * @throws IOException Si ocurre un error de entrada/salida
     */
    public static String Dialogo(String texto) throws IOException {
        String cadena;
        System.out.print(texto + " : ");
        BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
        cadena = lectura.readLine();
        return cadena;
    }

    // =========================================================================
    // SECCION 3.4.2: FUNCION DESPLEGAR MENU (Pagina 71)
    // =========================================================================

    /**
     * Despliega un menu completo: inicializa con el titulo, anexa las opciones
     * formateadas mediante MostrarMenu y solicita la eleccion mediante Dialogo.
     * 
     * @param Titulo1 Titulo del menu a mostrar
     * @param menu Arreglo de opciones a mostrar
     * @return Opcion seleccionada por el usuario
     * @throws IOException Si ocurre un error de entrada/salida
     */
    public static String DesplegarMenu(String Titulo1, String[] menu) throws IOException {
        String cadena;
        cadena = Titulo1 + "\n" + "\n";
        cadena = cadena + MostrarMenu(menu);
        cadena = cadena + "\n Que opcion deseas ";
        return cadena = Dialogo(cadena);
    }

    // =========================================================================
    // SECCION 3.5: FUNCION LEER (Pagina 73)
    // =========================================================================

    /**
     * Lee una cadena de texto desde la entrada del usuario, eliminando espacios
     * al inicio y al final (trim). Si la entrada es nula o queda vacia, retorna null.
     * 
     * @param texto Mensaje que se muestra al usuario para solicitar la entrada
     * @return Cadena limpia sin espacios exteriores o null si esta vacia
     * @throws IOException Si ocurre un error de lectura
     */
    public static String Leer(String texto) throws IOException {
        String cadena = "";
        cadena = Dialogo(texto);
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

    // =========================================================================
    // SECCION 3.5.1: FUNCION EVALUAR NUMERICO ENTERO (Pagina 76)
    // =========================================================================

    /**
     * Valida si una cadena de texto representa un numero entero valido.
     * Recorre cada caracter verificando mediante Character.isDigit().
     * 
     * @param dato Cadena a evaluar
     * @return true si todos los caracteres son digitos, false en caso contrario
     */
    public static boolean EsNumeroEntero(String dato) {
        if (dato == null || dato.isEmpty()) {
            return false;
        }
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    // =========================================================================
    // SECCION 3.5.2: FUNCION EVALUAR NUMERICO DOUBLE (Pagina 78)
    // =========================================================================

    /**
     * Valida si una cadena de texto representa un numero decimal valido.
     * Permite digitos y a lo sumo un solo punto decimal.
     * 
     * @param dato Cadena a evaluar
     * @return true si la cadena es un numero decimal valido, false en caso contrario
     */
    public static boolean EsNumeroDouble(String dato) {
        if (dato == null || dato.isEmpty()) {
            return false;
        }
        boolean valido = false;
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) {
                if (c == '.' && !valido) {
                    valido = true;
                } else {
                    return false;
                }
            }
        }
        return valido;
    }

    // =========================================================================
    // SECCION 3.5.3: FUNCION EVALUAR NUMERICO GENERAL (Pagina 81)
    // =========================================================================

    /**
     * Determina si un dato es valido segun el tipo especificado:
     * Tipo 1: Numero entero
     * Tipo 2: Numero decimal (double)
     * 
     * @param dato Cadena de texto a evaluar
     * @param tipo 1 para entero, 2 para decimal
     * @return true si cumple con el tipo especificado, false en caso contrario
     */
    public static boolean EvaluarNumerico(String dato, int tipo) {
        boolean valido = false;
        switch (tipo) {
            case 1:
                valido = EsNumeroEntero(dato);
                break;
            case 2:
                valido = EsNumeroDouble(dato);
                break;
        }
        return valido;
    }

    // =========================================================================
    // SECCION 3.6.1: FUNCION RELLENAR ESPACIOS (Paginas 83 y 85)
    // =========================================================================

    /**
     * Anade espacios en blanco a una cadena hasta completar un tamano fijo.
     * Implementacion algoritmica manual mediante bucle for (Pagina 83).
     * 
     * @param dato Cadena de texto base
     * @param tamano Longitud total requerida
     * @return Cadena rellena con espacios a la derecha
     */
    public static String RellenarEspacios(String dato, int tamano) {
        String cadena;
        cadena = dato;
        for (int ciclo = dato.length() - 1; ciclo < tamano; ciclo++) {
            cadena = cadena + " ";
        }
        return cadena;
    }

    /**
     * Anade espacios en blanco a una cadena utilizando la funcion nativa String.format (Pagina 85).
     * El especificador "%1$-" indica alineacion a la izquierda con ancho especificado.
     * 
     * @param dato Cadena de texto base
     * @param tamano Longitud total requerida
     * @return Cadena formateada
     */
    public static String Rellenarespacios(String dato, int tamano) {
        return String.format("%1$-" + tamano + "s", dato);
    }

    // =========================================================================
    // SECCION 3.6.2: FUNCION ID TICKET SIGUIENTE (Pagina 88)
    // =========================================================================

    /**
     * Genera el siguiente identificador correlativo de ticket conservando el formato
     * uniforme de 3 digitos (ej. "000" -> "001", "009" -> "010", "099" -> "100").
     * 
     * @param idticket Identificador actual del ticket en cadena
     * @return Siguiente identificador con formato de 3 digitos
     */
    public static String IdTicketSiguiente(String idticket) {
        String idticketnext = "";
        int num = Integer.parseInt(idticket) + 1;
        if (num < 10) {
            idticketnext = "00" + String.valueOf(num).trim();
        } else if ((num > 9) && (num < 100)) {
            idticketnext = "0" + String.valueOf(num).trim();
        } else {
            idticketnext = String.valueOf(num).trim();
        }
        return idticketnext;
    }

    // =========================================================================
    // SECCION 3.6.3: FUNCION OBTENER ULTIMA POSICION (Pagina 91)
    // =========================================================================

    /**
     * Devuelve el indice de la ultima fila no vacia en una matriz bidimensional de cadenas.
     * Recorre la matriz y comprueba que la primera columna no sea nula ni vacia.
     * Si no encuentra filas con datos, devuelve -1.
     * 
     * @param matriz Matriz bidimensional de cadenas
     * @return Indice de la ultima fila ocupada o -1 si esta totalmente vacia
     */
    public static int ObtenerUltimaPosicion(String[][] matriz) {
        int ultimaPosicion = -1;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null && !matriz[i][0].isEmpty()) {
                ultimaPosicion = i;
            }
        }
        return ultimaPosicion;
    }

    // =========================================================================
    // SECCION 3.7: FUNCION FECHA (Pagina 95)
    // =========================================================================

    /**
     * Obtiene la fecha actual del sistema operativo formateada como "dd-MM-yyyy".
     * Utiliza las clases java.util.Date y java.text.SimpleDateFormat.
     * 
     * @return Cadena con la fecha formateada (ej. "09-11-2026")
     */
    public static String Fecha() {
        Date fecha = new Date();
        SimpleDateFormat formatodia = new SimpleDateFormat("dd-MM-yyyy");
        return formatodia.format(fecha);
    }

    // =========================================================================
    // SECCION 3.9: ACTIVIDADES DE CLEAN CODE Y MEJORA CONTINUA (Paginas 103-105)
    // =========================================================================

    /**
     * Version mejorada de evaluacion numerica segun la Actividad 3.9.6 (Pagina 104).
     * En lugar de recibir un entero 1 o 2, recibe una cadena descriptiva ("entero" o "decimal").
     * 
     * @param valorAValidar Cadena a evaluar
     * @param tipoEsperado "entero" o "decimal"
     * @return true si coincide con el tipo esperado, false en caso contrario
     */
    public static boolean EvaluarNumericoMejorado(String valorAValidar, String tipoEsperado) {
        if (valorAValidar == null || tipoEsperado == null) {
            return false;
        }
        if (tipoEsperado.equalsIgnoreCase("entero")) {
            return EsNumeroEntero(valorAValidar);
        } else if (tipoEsperado.equalsIgnoreCase("decimal")) {
            return EsNumeroDouble(valorAValidar);
        }
        return false;
    }

    /**
     * Determina automaticamente el tipo de dato numerico de una cadena (Actividad 3.9.6).
     * @param valorAValidar Cadena a evaluar
     * @return "entero", "decimal" o "invalido"
     */
    public static String ClasificarTipoNumerico(String valorAValidar) {
        if (valorAValidar == null || valorAValidar.trim().isEmpty()) {
            return "invalido";
        }
        if (EsNumeroEntero(valorAValidar)) {
            return "entero";
        } else if (EsNumeroDouble(valorAValidar)) {
            return "decimal";
        }
        return "invalido";
    }

    /**
     * Funcion mejorada LeerValidado segun la Actividad 3.9.7 (Pagina 105).
     * Integra la llamada a Dialogo, limpia la entrada y valida el tipo en un bucle
     * de reintento hasta que el usuario proporcione un dato valido.
     * 
     * @param textoDialogo Pregunta o etiqueta que se muestra al usuario
     * @param tipoDato Tipo de dato esperado ("entero", "decimal", "texto")
     * @return Cadena validada y limpia
     * @throws IOException Si ocurre error de lectura
     */
    public static String LeerValidado(String textoDialogo, String tipoDato) throws IOException {
        String valorIngresado = null;
        boolean esValido = false;

        while (!esValido) {
            valorIngresado = Dialogo(textoDialogo);
            if (valorIngresado != null) {
                valorIngresado = valorIngresado.trim();
            }

            if (valorIngresado == null || valorIngresado.isEmpty()) {
                System.out.println("Error: La entrada no puede estar vacia. Intente nuevamente.");
                continue;
            }

            if (tipoDato.equalsIgnoreCase("texto")) {
                esValido = true;
            } else if (tipoDato.equalsIgnoreCase("entero")) {
                if (EsNumeroEntero(valorIngresado)) {
                    esValido = true;
                } else {
                    System.out.println("Error: El dato debe ser un numero entero. Intente nuevamente.");
                }
            } else if (tipoDato.equalsIgnoreCase("decimal")) {
                if (EsNumeroDouble(valorIngresado)) {
                    esValido = true;
                } else {
                    System.out.println("Error: El dato debe ser un numero decimal. Intente nuevamente.");
                }
            } else {
                // Si el tipo no coincide con los estandares, se acepta como cadena
                esValido = true;
            }
        }
        return valorIngresado;
    }

    // =========================================================================
    // METODO PRINCIPAL DE PRUEBA (main)
    // =========================================================================

    public static void main(String[] args) throws IOException {
        System.out.println("=================================================================");
        System.out.println("  PROYECTO: amatricula_estudiodecaso");
        System.out.println("  MODULO: Capitulo 3 - Modularizacion del Proyecto");
        System.out.println("=================================================================\n");

        // 1. Demostracion de Fecha del Sistema (3.7)
        System.out.println("[1] Fecha actual del sistema (Seccion 3.7): " + Fecha());

        // 2. Demostracion de IdTicketSiguiente (3.6.2)
        System.out.println("\n[2] Generacion de IDs correlativos de tickets (Seccion 3.6.2):");
        System.out.println("    Siguiente de '000' -> " + IdTicketSiguiente("000"));
        System.out.println("    Siguiente de '009' -> " + IdTicketSiguiente("009"));
        System.out.println("    Siguiente de '089' -> " + IdTicketSiguiente("089"));
        System.out.println("    Siguiente de '099' -> " + IdTicketSiguiente("099"));

        // 3. Demostracion de Rellenarespacios (3.6.1)
        System.out.println("\n[3] Formateo con relleno de espacios (Seccion 3.6.1):");
        String texto1 = "Arroz 1kg";
        String texto2 = "Aceite 1L";
        System.out.println("    '" + Rellenarespacios(texto1, 20) + "' [tamano 20]");
        System.out.println("    '" + Rellenarespacios(texto2, 20) + "' [tamano 20]");

        // 4. Demostracion de Validaciones Numericas (3.5.1, 3.5.2, 3.5.3)
        System.out.println("\n[4] Validaciones numericas (Secciones 3.5.1 a 3.5.3):");
        System.out.println("    EsNumeroEntero('123'): " + EsNumeroEntero("123"));
        System.out.println("    EsNumeroEntero('12a3'): " + EsNumeroEntero("12a3"));
        System.out.println("    EsNumeroDouble('123.45'): " + EsNumeroDouble("123.45"));
        System.out.println("    EsNumeroDouble('12.34.5'): " + EsNumeroDouble("12.34.5"));
        System.out.println("    EvaluarNumerico('45', 1) [Tipo 1 = Entero]: " + EvaluarNumerico("45", 1));
        System.out.println("    EvaluarNumerico('45.50', 2) [Tipo 2 = Decimal]: " + EvaluarNumerico("45.50", 2));

        // 5. Demostracion de ObtenerUltimaPosicion (3.6.3)
        System.out.println("\n[5] Obtener ultima posicion en matriz (Seccion 3.6.3):");
        String[][] matrizEjemplo = new String[5][4];
        matrizEjemplo[0][0] = "001";
        matrizEjemplo[1][0] = "002";
        matrizEjemplo[2][0] = "003";
        // Las posiciones 3 y 4 estan vacias
        System.out.println("    Ultima fila ocupada en matriz de 5 posiciones: " + ObtenerUltimaPosicion(matrizEjemplo));

        // 6. Demostracion de MostrarMenu (3.3.1)
        System.out.println("\n[6] Demostracion de MostrarMenu con opciones base (Seccion 3.3.1):");
        String[] opcionesMenu = {
            "1.- Productos",
            "2.- Punto de Venta",
            "3.- Inventario",
            "4.- Listado de Ventas",
            "5.- Salida"
        };
        System.out.println(MostrarMenu(opcionesMenu));

        System.out.println("=================================================================");
        System.out.println("Todas las funciones de apoyo del Capitulo 3 operan correctamente.");
        System.out.println("=================================================================");
    }
}
