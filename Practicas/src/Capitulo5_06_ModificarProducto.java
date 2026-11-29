import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_06_ModificarProducto.java
 * Referencia: Capitulo 5 - Seccion 5.7 (Paginas 168-171)
 * Descripcion: Procedimiento que actualiza el precio de un producto en la matriz
 * validando entrada nula, existencia del codigo y formato numerico valido.
 */
public class Capitulo5_06_ModificarProducto {

    private static final BufferedReader LECTURA_CONSOLA = new BufferedReader(new InputStreamReader(System.in));

    public static String Dialogo(String texto) throws IOException {
        System.out.print(texto + " : ");
        return LECTURA_CONSOLA.readLine();
    }

    public static String Leer(String texto) throws IOException {
        String cadena = Dialogo(texto);
        if (cadena != null) {
            cadena = cadena.trim();
            if (cadena.isEmpty()) {
                cadena = null;
            }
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
                if (c == '.' && !valido) {
                    valido = true;
                } else {
                    return false;
                }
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

    public static String MostrarProducto(String[] vproducto) {
        String codigo = RellenarEspacios(vproducto[0], 5);
        String producto = RellenarEspacios(vproducto[1], 30);
        String precio = RellenarEspacios(vproducto[2], 10);
        String cantidad = RellenarEspacios(vproducto[3], 10);
        return codigo.concat(producto + precio + cantidad);
    }

    public static String MostrarLista(String[][] vproductos) {
        String salida = "";
        for (int ciclo = 0; ciclo < vproductos.length; ciclo++) {
            String[] vproducto = {
                vproductos[ciclo][0], vproductos[ciclo][1],
                vproductos[ciclo][2], vproductos[ciclo][3]
            };
            salida = salida.concat(MostrarProducto(vproducto) + "\n");
        }
        return salida;
    }

    public static int ExisteProducto(String codigo, String[][] vproductos) {
        int enc = -1;
        int pos = 0;
        int tam = vproductos.length;
        for (int ciclo = 0; ciclo < tam; ciclo++) {
            if (vproductos[ciclo][0].compareTo(codigo.trim()) == 0) {
                enc = pos;
            }
            pos++;
        }
        return enc;
    }

    /**
     * Procedimiento ModificarProducto del Capitulo 5 (Pagina 171).
     * @param vproductos Matriz bidimensional de productos
     * @throws IOException Si ocurre un error de entrada/salida
     */
    public static void ModificarProducto(String[][] vproductos) throws IOException {
        String codigo, precio;
        int posicion;
        String info = MostrarLista(vproductos);
        codigo = Leer(info + "\nIntroduce el codigo del producto a modificar");
        if (codigo != null) {
            posicion = ExisteProducto(codigo, vproductos);
            if (posicion > -1) {
                String[] vproducto = {
                    vproductos[posicion][0],
                    vproductos[posicion][1],
                    vproductos[posicion][2],
                    vproductos[posicion][3]
                };
                precio = Leer("\nIntroduce el precio de " + MostrarProducto(vproducto) + " ");
                if (precio != null) {
                    if (EvaluarNumerico(precio, 2) || EvaluarNumerico(precio, 1)) {
                        vproductos[posicion][2] = precio;
                        System.out.println("Producto modificado con exito.");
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
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.7: PROCEDIMIENTO MODIFICAR PRODUCTO");
        System.out.println("==============================================================\n");

        String[][] productos = Capitulo5_02_CargarProductosDirecta.CargarProductos();
        ModificarProducto(productos);

        System.out.println("\n--- Catalogo actualizado ---");
        System.out.println(MostrarLista(productos));
    }
}
