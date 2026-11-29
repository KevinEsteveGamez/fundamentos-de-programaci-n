import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo4_06_Main.java
 * Referencia: Capitulo 4 - Seccion 4.6.2 (Pagina 136)
 * Descripcion: Funcion principal (main) del proyecto. Representa el punto de entrada
 * oficial que inicia la ejecucion del sistema invocando al procedimiento MenuPrincipal().
 */
public class Capitulo4_06_Main {

    /**
     * Punto de entrada de la aplicacion en Java (Pagina 136).
     * @param args Argumentos de linea de comandos
     * @throws IOException Si ocurre un error de entrada/salida
     */
    public static void main(String[] args) throws IOException {
        System.out.println("=================================================");
        System.out.println("  INICIANDO SISTEMA DE PUNTO DE VENTA (CAPITULO 4)");
        System.out.println("=================================================\n");

        // Invoca el Menu Principal del proyecto
        Capitulo4_05_MenuPrincipalActualizado.MenuPrincipal();
    }
}
