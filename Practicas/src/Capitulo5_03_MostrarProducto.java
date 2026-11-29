/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_03_MostrarProducto.java
 * Referencia: Capitulo 5 - Seccion 5.4 (Paginas 161-162)
 * Descripcion: Funcion que recibe el arreglo de un producto individual y lo formatea
 * en columnas alineadas (5, 30, 10, 10 caracteres) utilizando RellenarEspacios.
 */
public class Capitulo5_03_MostrarProducto {

    /**
     * Funcion de apoyo del Capitulo 3 para rellenar con espacios hasta un ancho fijo.
     */
    public static String RellenarEspacios(String dato, int tamano) {
        return String.format("%1$-" + tamano + "s", dato);
    }

    /**
     * Formatea los 4 atributos de un producto en una sola linea tabular (Pagina 162).
     * @param vproducto Arreglo con [0] codigo, [1] nombre, [2] precio, [3] cantidad
     * @return Cadena tabulada lista para imprimir
     */
    public static String MostrarProducto(String[] vproducto) {
        String codigo = RellenarEspacios(vproducto[0], 5);
        String producto = RellenarEspacios(vproducto[1], 30);
        String precio = RellenarEspacios(vproducto[2], 10);
        String cantidad = RellenarEspacios(vproducto[3], 10);
        String cadena = codigo.concat(producto + precio + cantidad);
        return cadena;
    }

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.4: FUNCION MOSTRAR PRODUCTO");
        System.out.println("==============================================================\n");

        String[] productoEjemplo1 = { "001", "Arroz 1kg", "35", "10" };
        String[] productoEjemplo2 = { "005", "Leche 1L", "35", "10" };
        String[] productoEjemplo3 = { "006", "Huevos 12 unidades", "45", "10" };

        System.out.println(MostrarProducto(productoEjemplo1));
        System.out.println(MostrarProducto(productoEjemplo2));
        System.out.println(MostrarProducto(productoEjemplo3));
    }
}
