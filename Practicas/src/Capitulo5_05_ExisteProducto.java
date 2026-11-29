/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_05_ExisteProducto.java
 * Referencia: Capitulo 5 - Seccion 5.6 (Paginas 166-167)
 * Descripcion: Funcion de busqueda secuencial en la matriz de productos por codigo.
 * Compara eliminando espacios en blanco con trim() y devuelve la fila encontrada o -1.
 */
public class Capitulo5_05_ExisteProducto {

    /**
     * Busca un producto en la matriz por su codigo identificador (Pagina 167).
     * @param codigo Codigo del producto buscado
     * @param vproductos Matriz bidimensional de productos
     * @return Indice de la fila encontrada o -1 si no existe
     */
    public static int ExisteProducto(String codigo, String[][] vproductos) {
        int enc, pos, tam, ciclo;
        enc = -1;
        pos = 0;
        tam = vproductos.length;
        for (ciclo = 0; ciclo < tam; ciclo++) {
            if (vproductos[ciclo][0].compareTo(codigo.trim()) == 0) {
                enc = pos;
            }
            pos++;
        }
        return enc;
    }

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - SECCION 5.6: FUNCION EXISTE PRODUCTO");
        System.out.println("==============================================================\n");

        String[][] productos = Capitulo5_02_CargarProductosDirecta.CargarProductos();

        String[] codigosPrueba = { "001", " 005 ", "010", "999" };
        for (String codigo : codigosPrueba) {
            int pos = ExisteProducto(codigo, productos);
            if (pos > -1) {
                System.out.printf("Codigo '%s' encontrado en fila %d -> %s ($%s)\n",
                    codigo, pos, productos[pos][1], productos[pos][2]);
            } else {
                System.out.printf("Codigo '%s' -> No existe en el catalogo (retorno: %d)\n",
                    codigo, pos);
            }
        }
    }
}
