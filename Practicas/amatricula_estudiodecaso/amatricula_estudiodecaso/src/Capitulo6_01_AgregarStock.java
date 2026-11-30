import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo6_01_AgregarStock.java
 * Referencia: Capitulo 6 - Seccion 6.2 (Paginas 197-200)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Implementa el procedimiento AgregarStock para sumar existencias a un
 * producto existente en la matriz estatica String[][], validando codigo y cantidad numerica.
 */
public class Capitulo6_01_AgregarStock {

    private static final BufferedReader LECTURA_CONSOLA = new BufferedReader(new InputStreamReader(System.in));

    public static String Dialogo(String texto) throws IOException {
        System.out.print(texto + " : ");
        return LECTURA_CONSOLA.readLine();
    }

    public static String Leer(String texto) throws IOException {
        String cadena = Dialogo(texto);
        if (cadena != null) {
            cadena = cadena.trim();
            if (cadena.isEmpty()) cadena = null;
        }
        return cadena;
    }

    public static boolean EsNumeroEntero(String dato) {
        if (dato == null || dato.isEmpty()) return false;
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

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

    public static boolean EvaluarNumerico(String dato, int tipo) {
        boolean valido = false;
        switch (tipo) {
            case 1: valido = EsNumeroEntero(dato); break;
            case 2: valido = EsNumeroDouble(dato); break;
        }
        return valido;
    }

    public static String RellenarEspacios(String dato, int tamano) {
        return String.format("%1$-" + tamano + "s", dato);
    }

    public static String[][] CargarProductos() {
        return new String[][] {
            { "001", "Arroz 1kg", "35", "10" },
            { "002", "Azucar 1kg", "25", "10" },
            { "003", "Harina 1kg", "28", "10" },
            { "004", "Aceite 1L", "50", "10" },
            { "005", "Leche 1L", "35", "10" },
            { "006", "Huevos 12 unidades", "45", "10" },
            { "007", "Fideos 500g", "20", "10" },
            { "008", "Sal 1kg", "15", "10" },
            { "009", "Pasta de tomate 400g", "25", "10" },
            { "010", "Atun lata 170g", "35", "10" }
        };
    }

    public static String MostrarProducto(String[] vproducto) {
        String codigo = RellenarEspacios(vproducto[0], 5);
        String producto = RellenarEspacios(vproducto[1], 30);
        String precio = RellenarEspacios(vproducto[2], 10);
        String cantidad = RellenarEspacios(vproducto[3], 10);
        return codigo.concat(producto + precio + cantidad);
    }

    public static String MostrarLista(String[][] vproductos) {
        String salida = "";
        for (int ciclo = 0; ciclo < 10; ciclo++) {
            String[] vproducto = {
                vproductos[ciclo][0], vproductos[ciclo][1],
                vproductos[ciclo][2], vproductos[ciclo][3]
            };
            salida = salida.concat(MostrarProducto(vproducto) + "\n");
        }
        return salida;
    }

    public static int ExisteProducto(String codigo, String[][] vproductos) {
        int enc = -1, pos = 0, tam = vproductos.length;
        for (int ciclo = 0; ciclo < tam; ciclo++) {
            if (vproductos[ciclo][0].compareTo(codigo.trim()) == 0) {
                enc = pos;
            }
            pos++;
        }
        return enc;
    }

    /**
     * Procedimiento AgregarStock segun el Capitulo 6, Seccion 6.2 (Pagina 200).
     */
    public static void AgregarStock(String[][] vproductos) throws IOException {
        String codigo, cantidad;
        int posicion;
        String info = MostrarLista(vproductos);
        codigo = Leer(info + "\nIntroduce el codigo del producto a modificar");
        if (codigo != null) {
            posicion = ExisteProducto(codigo, vproductos);
            if (posicion > -1) {
                String[] vproducto = {
                    vproductos[posicion][0],
                    vproductos[posicion][1],
                    vproductos[posicion][3],
                    ""
                };
                cantidad = Leer("\nIntroduce la Cantidad de Stock a Agregar " + MostrarProducto(vproducto) + " ");
                if (cantidad != null) {
                    if (EvaluarNumerico(cantidad, 2) || EvaluarNumerico(cantidad, 1)) {
                        String nuevacantidad = String.valueOf((Integer.valueOf(cantidad) + Integer.valueOf(vproducto[2])));
                        vproductos[posicion][3] = nuevacantidad;
                    } else {
                        System.out.println("no es un valor numerico");
                    }
                } else {
                    System.out.println(" dato nulo");
                }
            } else {
                System.out.println("no existe el codigo");
            }
        } else {
            System.out.println(" dato nulo");
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("====================================================");
        System.out.println("  CAPITULO 6 - SECCION 6.2: PROCEDIMIENTO AGREGAR STOCK");
        System.out.println("====================================================");
        String[][] productos = CargarProductos();
        AgregarStock(productos);
        System.out.println("\n--- Catalogo resultante ---");
        System.out.println(MostrarLista(productos));
    }
}
