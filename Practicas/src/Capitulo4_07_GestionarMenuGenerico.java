import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo4_07_GestionarMenuGenerico.java
 * Referencia: Capitulo 4 - Actividad 4.8.5 (Pagina 144) y Clean Code (Paginas 141-142)
 * Descripcion: Gestor Generico de Menus basado en el principio DRY (Don't Repeat Yourself).
 * En lugar de repetir bucles do-while y sentencias switch en cada submenu,
 * la funcion GestionarMenu recibe el titulo, el arreglo de opciones y un arreglo paralelo
 * de acciones ejecutables (Runnable/lambdas) junto con identificadores semanticos.
 */
public class Capitulo4_07_GestionarMenuGenerico {

    public static String Dialogo(String textoPregunta) throws IOException {
        System.out.print(textoPregunta + " : ");
        BufferedReader lectorEntrada = new BufferedReader(new InputStreamReader(System.in));
        return lectorEntrada.readLine();
    }

    public static String MostrarMenu(String[] listaOpciones) {
        StringBuilder menuConstruido = new StringBuilder();
        for (String opcionTexto : listaOpciones) {
            menuConstruido.append(opcionTexto).append("\n");
        }
        return menuConstruido.toString();
    }

    public static String DesplegarMenu(String tituloEncabezado, String[] listaOpciones) throws IOException {
        String contenidoVisual = tituloEncabezado + "\n\n" + MostrarMenu(listaOpciones) + "\n Que opcion deseas ";
        return Dialogo(contenidoVisual);
    }

    /**
     * Actividad 4.8.5: Funcion generica que administra el ciclo de vida de cualquier menu.
     * Aplica Clean Code con nombres de variables semanticos y expresion funcional (Runnable).
     * 
     * @param tituloMenu Titulo que identifica al modulo
     * @param opcionesMenu Arreglo con el texto de las opciones
     * @param accionesMenu Arreglo de funciones/acciones a ejecutar para cada opcion (de 1 a N-1)
     * @throws IOException Si ocurre un error de lectura
     */
    public static void GestionarMenu(String tituloMenu, String[] opcionesMenu, Runnable[] accionesMenu) throws IOException {
        String opcionSeleccionada = "0";
        int totalOpciones = opcionesMenu.length;
        String valorSalida = String.valueOf(totalOpciones);

        boolean continuarEnMenu = true;

        do {
            opcionSeleccionada = DesplegarMenu(tituloMenu, opcionesMenu);

            if (opcionSeleccionada == null || opcionSeleccionada.trim().isEmpty()) {
                System.out.println(">> Advertencia: Opcion incorrecta (entrada vacia).");
                continue;
            }

            opcionSeleccionada = opcionSeleccionada.trim();

            if (opcionSeleccionada.equals(valorSalida)) {
                System.out.println(">> Cerrando modulo: " + tituloMenu);
                continuarEnMenu = false;
            } else {
                try {
                    int indiceOpcion = Integer.parseInt(opcionSeleccionada) - 1;
                    if (indiceOpcion >= 0 && indiceOpcion < accionesMenu.length && accionesMenu[indiceOpcion] != null) {
                        accionesMenu[indiceOpcion].run();
                    } else {
                        System.out.println(">> Error: No existe la opcion seleccionada [" + opcionSeleccionada + "].");
                    }
                } catch (NumberFormatException e) {
                    System.out.println(">> Error: Ingrese unicamente el numero de la opcion deseada.");
                }
            }

        } while (continuarEnMenu);
    }

    public static void main(String[] args) throws IOException {
        System.out.println("==================================================================");
        System.out.println("  CAPITULO 4 - ACTIVIDAD 4.8.5: GESTOR GENERICO DE MENUS (DRY)");
        System.out.println("==================================================================\n");

        // Ejemplo: Gestionar Menu de Inventarios con el Gestor Generico
        String tituloInventario = "--- Gestion de Inventarios (Modulo Generico) ---";
        String[] opcionesInventario = {
            "1.- Listado de Inventario",
            "2.- Agregar Existencias al Stock",
            "3.- Salir"
        };

        Runnable[] accionesInventario = {
            () -> System.out.println("\n[ACCION]: Desplegando catalogo completo de articulos en inventario..."),
            () -> System.out.println("\n[ACCION]: Abriendo asistente de recepcion de mercancia y stock..."),
        };

        GestionarMenu(tituloInventario, opcionesInventario, accionesInventario);
    }
}
