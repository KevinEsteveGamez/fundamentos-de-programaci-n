/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_02_CargarProductosDirecta.java
 * Referencia: Capitulo 5 - Seccion 5.3.2 (Paginas 159-160)
 * Descripcion: Inicializacion directa de la matriz de productos mediante un bloque
 * de llaves {}, definiendo dimensiones y datos en una sola instruccion compacta.
 */
public class Capitulo5_02_CargarProductosDirecta {

    static String[][] productos;

    /**
     * Inicializa y retorna la matriz de productos de 10x4 de forma directa (Pagina 160).
     * @return Matriz de productos cargada
     */
    public static String[][] CargarProductos() {
        String[][] producto = {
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
        return producto;
    }

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.3.2: CARGAR PRODUCTOS (DIRECTA)");
        System.out.println("==============================================================\n");

        productos = CargarProductos();

        for (String[] fila : productos) {
            System.out.printf("Codigo: %-4s | Producto: %-22s | Precio: $%-4s | Cantidad: %s\n",
                fila[0], fila[1], fila[2], fila[3]);
        }
    }
}
