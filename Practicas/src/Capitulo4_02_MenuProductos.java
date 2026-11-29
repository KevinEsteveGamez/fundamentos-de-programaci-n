import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo4_02_MenuProductos.java
 * Referencia: Capitulo 4 - Seccion 4.2 (Paginas 116-117)
 * Descripcion: Procedimiento para operar el Menu de Productos, el cual gestiona
 * las opciones de modificacion, listado y salida del catalogo de articulos.
 */
public class Capitulo4_02_MenuProductos {

    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        for (String info : opciones) {
            cadena = cadena + info + "\n";
        }
        return cadena;
    }

    public static String Dialogo(String texto) throws IOException {
        String cadena;
        System.out.print(texto + " : ");
        BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
        cadena = lectura.readLine();
        return cadena;
    }

    public static String DesplegarMenu(String Titulo1, String[] menu) throws IOException {
        String cadena;
        cadena = Titulo1 + "\n\n";
        cadena = cadena + MostrarMenu(menu);
        cadena = cadena + "\n Que opcion deseas ";
        return cadena = Dialogo(cadena);
    }

    /**
     * Procedimiento MenuProductos del Capitulo 4 (Pagina 117).
     * @throws IOException Si ocurre error de lectura en consola
     */
    public static void MenuProductos() throws IOException {
        String[] datosmenuproductos = {
            "1.-Modificar ",
            "2.-Listado ",
            "3.-Salida "
        };
        String opcion = "0";

        do {
            opcion = DesplegarMenu("Opciones de Productos", datosmenuproductos);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else {
                switch (opcion) {
                    case "1":
                        System.out.println("Modificar Precio Producto ");
                        break;
                    case "2":
                        System.out.println("Listado Producto ");
                        break;
                    case "3":
                        System.out.println("Salida del Sistema ");
                        break;
                    default:
                        System.out.println("No existe esta opcion ");
                        break;
                }
            }
        } while (opcion.compareTo("3") != 0);
    }

    public static void main(String[] args) throws IOException {
        System.out.println("=================================================");
        System.out.println("  CAPITULO 4 - SECCION 4.2: MENU DE PRODUCTOS");
        System.out.println("=================================================\n");
        MenuProductos();
    }
}
