import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo6_02_MenuInventarioActualizado.java
 * Referencia: Capitulo 6 - Seccion 6.3.2 (Paginas 203-205)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Actualizacion de MenuInventario para recibir la matriz vproductos
 * y enlazar las opciones de listado (MostrarLista) y reabastecimiento (AgregarStock).
 */
public class Capitulo6_02_MenuInventarioActualizado {

    private static final BufferedReader LECTURA_CONSOLA = new BufferedReader(new InputStreamReader(System.in));

    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        for (String info : opciones) {
            cadena = cadena + info + "\n";
        }
        return cadena;
    }

    public static String Dialogo(String texto) throws IOException {
        System.out.print(texto + " : ");
        return LECTURA_CONSOLA.readLine();
    }

    public static String DesplegarMenu(String Titulo1, String[] menu) throws IOException {
        String cadena = Titulo1 + "\n\n" + MostrarMenu(menu) + "\n Que opcion deseas ";
        return Dialogo(cadena);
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

    public static String MostrarProducto(String[] vproducto) {
        return RellenarEspacios(vproducto[0], 5)
            .concat(RellenarEspacios(vproducto[1], 30)
                + RellenarEspacios(vproducto[2], 10)
                + RellenarEspacios(vproducto[3], 10));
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

    public static void AgregarStock(String[][] vproductos) throws IOException {
        String codigo, cantidad;
        int posicion;
        String info = MostrarLista(vproductos);
        codigo = Leer(info + "\nIntroduce el codigo del producto a modificar");
        if (codigo != null) {
            posicion = ExisteProducto(codigo, vproductos);
            if (posicion > -1) {
                String[] vproducto = {
                    vproductos[posicion][0], vproductos[posicion][1],
                    vproductos[posicion][3], ""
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

    /**
     * Procedimiento MenuInventario actualizado (Seccion 6.3.2, Pagina 205).
     */
    public static void MenuInventario(String[][] vproductos) throws IOException {
        String[] datosmenuinventario = { "1.-Listado ", "2.-Agregar ", "3.-Salida " };
        String opcion = "0";
        do {
            opcion = DesplegarMenu("Opciones de Inventarios", datosmenuinventario);
            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else {
                switch (opcion) {
                    case "1":
                        System.out.println(MostrarLista(vproductos));
                        break;
                    case "2":
                        AgregarStock(vproductos);
                        break;
                    case "3":
                        System.out.println("Salida del Sistema ");
                        break;
                    default:
                        System.out.println("No existe esta opcion ");
                        break;
                }
            }
        } while (opcion == null || opcion.compareTo("3") != 0);
    }

    public static void main(String[] args) throws IOException {
        String[][] productos = {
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
        MenuInventario(productos);
    }
}
