import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo4_01_MenuPrincipalInicial.java
 * Referencia: Capitulo 4 - Seccion 4.1 (Paginas 110-113)
 * Descripcion: Procedimiento inicial del Menu Principal. En esta primera fase,
 * cada opcion despliega un mensaje estatico en consola para verificar el flujo
 * de navegacion con bucle do-while y sentencia switch.
 */
public class Capitulo4_01_MenuPrincipalInicial {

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
     * Procedimiento MenuPrincipal inicial del Capitulo 4 (Pagina 113).
     * @throws IOException Si ocurre error de lectura en consola
     */
    public static void MenuPrincipal() throws IOException {
        String[] datosmenuprincipal = {
            "1.-Productos ",
            "2.-Punto de Venta ",
            "3.-Inventario ",
            "4.-Salida ",
            "5.-Salida "
        };
        String opcion = "0";

        do {
            opcion = DesplegarMenu("Menu de Punto de Tienda de Abarrotes la Pequeña", datosmenuprincipal);

            if (opcion == null) {
                System.out.println("opcion incorrecta ");
            } else {
                switch (opcion) {
                    case "1":
                        System.out.println(" Menu de Productos ");
                        break;
                    case "2":
                        System.out.println(" Menu de Punto de Venta ");
                        break;
                    case "3":
                        System.out.println(" Menu de Inventario ");
                        break;
                    case "4":
                        System.out.println(" Ventas ");
                        break;
                    case "5":
                        System.out.println("Salida del Sistema ");
                        break;
                    default:
                        System.out.println("No existe esta opcion ");
                        break;
                }
            }
        } while (opcion.compareTo("5") != 0);
    }

    public static void main(String[] args) throws IOException {
        System.out.println("=================================================");
        System.out.println("  CAPITULO 4 - SECCION 4.1: MENU PRINCIPAL INICIAL");
        System.out.println("=================================================\n");
        MenuPrincipal();
    }
}
