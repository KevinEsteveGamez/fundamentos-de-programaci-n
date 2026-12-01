import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Proyecto: a2261330032_tarea17_cadenas
 * Archivo: UtilidadesCap3.java
 * Funciones transversales de apoyo del Capitulo 3 del libro y validadores
 * extendidos para lectura segura de datos numericos en operaciones matriciales.
 *
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032, Grupo: 2 K)
 * Profesor: Eduardo Alvarez Navarro
 */
public class UtilidadesCap3 {

    private static final BufferedReader LECTURA_CONSOLA = new BufferedReader(new InputStreamReader(System.in));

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
     * Valida si una cadena representa un numero entero positivo (Cap. 3, Secc. 3.5.1).
     */
    public static boolean EsNumeroEntero(String dato) {
        if (dato == null || dato.isEmpty()) return false;
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /**
     * Valida si una cadena representa un numero decimal positivo (Cap. 3, Secc. 3.5.2).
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
     * Selector de validacion numerica del libro (Cap. 3, Secc. 3.5.3).
     * tipo = 1 -> entero sin signo; tipo = 2 -> decimal sin signo.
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
     * Verifica si una cadena es un numero valido permitiendo signo negativo opcional
     * y reutilizando EvaluarNumerico() del Capitulo 3.
     */
    public static boolean EsNumeroConSigno(String dato, boolean permitirDecimal) {
        if (dato == null || dato.isEmpty()) return false;
        String cuerpo = dato;
        if (dato.startsWith("-") || dato.startsWith("+")) {
            cuerpo = dato.substring(1);
        }
        if (cuerpo.isEmpty()) return false;
        if (EvaluarNumerico(cuerpo, 1)) return true;
        return permitirDecimal && EvaluarNumerico(cuerpo, 2);
    }

    /**
     * Lee un entero validado con reintento hasta obtener un dato valido.
     */
    public static int LeerEnteroSeguro(String etiqueta) throws IOException {
        while (true) {
            String entrada = Leer(etiqueta);
            if (EsNumeroConSigno(entrada, false)) {
                return Integer.parseInt(entrada);
            }
            System.out.println("Dato incorrecto (ingrese un numero entero valido).");
        }
    }

    /**
     * Lee un numero real validado (entero o decimal con signo) con reintento.
     */
    public static double LeerRealSeguro(String etiqueta) throws IOException {
        while (true) {
            String entrada = Leer(etiqueta);
            if (EsNumeroConSigno(entrada, true)) {
                return Double.parseDouble(entrada);
            }
            System.out.println("Dato incorrecto (ingrese un numero real valido).");
        }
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
}

