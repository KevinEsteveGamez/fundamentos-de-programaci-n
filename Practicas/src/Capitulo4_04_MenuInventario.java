import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo4_04_MenuInventario.java
 * Referencia: Capitulo 4 - Seccion 4.4 (Paginas 127-129)
 * Descripcion: Procedimiento para la administracion y navegacion del modulo de inventario.
 * Ofrece opciones estructuradas para consultar existencias, agregar stock y salir.
 */
public class Capitulo4_04_MenuInventario {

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
     * Procedimiento MenuInventario del Capitulo 4 (Pagina 129).
     * @throws IOException Si ocurre error de lectura en consola
     */
    public static void MenuInventario() throws IOException {
        String[] datosmenuinventario = {
            "1.-Listado ",
            "2.-Agregar ",
            "3.-Salida "
        };
        String opcion = "0";

        do {
            opcion = DesplegarMenu("Opciones de Inventarios", datosmenuinventario);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else {
                switch (opcion) {
                    case "1":
                        System.out.println("Listado de Inventario ");
                        break;
                    case "2":
                        System.out.println("Agregar Inventario ");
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
        System.out.println("  CAPITULO 4 - SECCION 4.4: MENU DE INVENTARIOS");
        System.out.println("=================================================\n");
        MenuInventario();
    }
}
