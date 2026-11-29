import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_07_MenuProductosActualizado.java
 * Referencia: Capitulo 5 - Seccion 5.8.2 (Paginas 174-176)
 * Descripcion: Actualizacion del procedimiento MenuProductos para recibir la matriz
 * de productos como parametro y conectar las opciones 1 (Modificar) y 2 (Listado)
 * con sus funcionalidades reales.
 */
public class Capitulo5_07_MenuProductosActualizado {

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
        String cadena = Titulo1 + "\n\n";
        cadena = cadena + MostrarMenu(menu);
        cadena = cadena + "\n Que opcion deseas ";
        return Dialogo(cadena);
    }

    /**
     * MenuProductos actualizado del Capitulo 5 (Pagina 176).
     * @param vproductos Matriz con los productos del catalogo
     * @throws IOException Si ocurre un error de entrada/salida
     */
    public static void MenuProductos(String[][] vproductos) throws IOException {
        String[] datosmenuproductos = { "1.-Modificar ", "2.-Listado ", "3.-Salida " };
        String opcion = "0";
        do {
            opcion = DesplegarMenu("Opciones de Productos", datosmenuproductos);
            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else {
                switch (opcion) {
                    case "1":
                        Capitulo5_06_ModificarProducto.ModificarProducto(vproductos);
                        break;
                    case "2":
                        System.out.println(Capitulo5_04_MostrarLista.MostrarLista(vproductos));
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
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.8.2: MENU PRODUCTOS ACTUALIZADO");
        System.out.println("==============================================================\n");

        String[][] productos = Capitulo5_02_CargarProductosDirecta.CargarProductos();
        MenuProductos(productos);
    }
}
