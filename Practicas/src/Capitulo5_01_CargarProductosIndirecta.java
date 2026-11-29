/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_01_CargarProductosIndirecta.java
 * Referencia: Capitulo 5 - Secciones 5.2.2 y 5.3.1 (Paginas 150, 155-156)
 * Descripcion: Declaracion global de la matriz estatica de productos y carga
 * mediante el metodo indirecto (primero dimensionar 10x4, luego asignar celda por celda).
 */
public class Capitulo5_01_CargarProductosIndirecta {

    // Declaracion global de la matriz de productos (Seccion 5.2.2, Pagina 150)
    static String[][] productos;

    /**
     * Crea una matriz de 10 filas x 4 columnas y la llena celda por celda (Pagina 155-156).
     * Columnas: [0] Codigo, [1] Producto, [2] Precio, [3] Cantidad.
     * @return Matriz de productos inicializada
     */
    public static String[][] CargarProductos() {
        String[][] producto = new String[10][4];

        producto[0][0] = "001";
        producto[0][1] = "Arroz 1kg";
        producto[0][2] = "35";
        producto[0][3] = "10";

        producto[1][0] = "002";
        producto[1][1] = "Azucar 1kg";
        producto[1][2] = "25";
        producto[1][3] = "10";

        producto[2][0] = "003";
        producto[2][1] = "Harina 1kg";
        producto[2][2] = "28";
        producto[2][3] = "10";

        producto[3][0] = "004";
        producto[3][1] = "Aceite 1L";
        producto[3][2] = "50";
        producto[3][3] = "10";

        producto[4][0] = "005";
        producto[4][1] = "Leche 1L";
        producto[4][2] = "35";
        producto[4][3] = "10";

        producto[5][0] = "006";
        producto[5][1] = "Huevos 12 unidades";
        producto[5][2] = "45";
        producto[5][3] = "10";

        producto[6][0] = "007";
        producto[6][1] = "Fideos 500g";
        producto[6][2] = "20";
        producto[6][3] = "10";

        producto[7][0] = "008";
        producto[7][1] = "Sal 1kg";
        producto[7][2] = "15";
        producto[7][3] = "10";

        producto[8][0] = "009";
        producto[8][1] = "Pasta de tomate 400g";
        producto[8][2] = "25";
        producto[8][3] = "10";

        producto[9][0] = "010";
        producto[9][1] = "Atun lata 170g";
        producto[9][2] = "35";
        producto[9][3] = "10";

        return producto;
    }

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.3.1: CARGAR PRODUCTOS (INDIRECTA)");
        System.out.println("==============================================================\n");

        productos = CargarProductos();

        System.out.println("Total de productos cargados: " + productos.length);
        System.out.println("Columnas por producto: " + productos[0].length + "\n");

        for (int i = 0; i < productos.length; i++) {
            System.out.printf("Fila %d -> Codigo: %-4s | Producto: %-22s | Precio: $%-4s | Stock: %s\n",
                i, productos[i][0], productos[i][1], productos[i][2], productos[i][3]);
        }
    }
}
