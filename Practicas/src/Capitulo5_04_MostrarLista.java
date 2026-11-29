/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_04_MostrarLista.java
 * Referencia: Capitulo 5 - Seccion 5.5 (Paginas 163-165)
 * Descripcion: Funcion que recorre la matriz bidimensional de productos (10x4),
 * formatea cada fila mediante MostrarProducto y devuelve el listado tabular completo.
 */
public class Capitulo5_04_MostrarLista {

    public static String RellenarEspacios(String dato, int tamano) {
        return String.format("%1$-" + tamano + "s", dato);
    }

    public static String MostrarProducto(String[] vproducto) {
        String codigo = RellenarEspacios(vproducto[0], 5);
        String producto = RellenarEspacios(vproducto[1], 30);
        String precio = RellenarEspacios(vproducto[2], 10);
        String cantidad = RellenarEspacios(vproducto[3], 10);
        String cadena = codigo.concat(producto + precio + cantidad);
        return cadena;
    }

    /**
     * Genera la cadena completa con el listado de todos los productos de la matriz (Pagina 165).
     * @param vproductos Matriz bidimensional de 10x4 con el catalogo
     * @return Cadena multilinea con todos los productos tabulados
     */
    public static String MostrarLista(String[][] vproductos) {
        String salida = "";
        for (int ciclo = 0; ciclo < 10; ciclo++) {
            String[] vproducto = {
                vproductos[ciclo][0],
                vproductos[ciclo][1],
                vproductos[ciclo][2],
                vproductos[ciclo][3]
            };
            String cadena = MostrarProducto(vproducto);
            salida = salida.concat(cadena + "\n");
        }
        return salida;
    }

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.5: FUNCION MOSTRAR LISTA");
        System.out.println("==============================================================\n");

        String[][] productos = Capitulo5_02_CargarProductosDirecta.CargarProductos();
        System.out.println(MostrarLista(productos));
    }
}
