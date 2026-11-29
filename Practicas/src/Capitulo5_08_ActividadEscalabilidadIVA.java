import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Proyecto: amatricula_estudiodecaso
 * Archivo: Capitulo5_08_ActividadEscalabilidadIVA.java
 * Referencia: Capitulo 5 - Actividades 5.11.1 (Clean Code) y 5.11.5 (Escalabilidad e IVA) (Paginas 188-192)
 * Descripcion:
 * - Amplia la matriz de productos a 20 filas x 5 columnas agregando el porcentaje de IVA ("0" si exento).
 * - Actualiza CargarProductos() con 20 articulos completos.
 * - Actualiza MostrarProducto() para imprimir las 5 columnas alineadas, impactando automaticamente
 *   a MostrarLista() y busqueda individual (demostrando abstraccion y reutilizacion).
 * - Aplica nombres semanticos de Clean Code (matrizProductos, indiceFila, posicionFila, codigoBuscado).
 */
public class Capitulo5_08_ActividadEscalabilidadIVA {

    static String[][] matrizProductos;

    private static final BufferedReader LECTURA_CONSOLA = new BufferedReader(new InputStreamReader(System.in));

    public static String Dialogo(String texto) throws IOException {
        System.out.print(texto + " : ");
        return LECTURA_CONSOLA.readLine();
    }

    public static String Leer(String texto) throws IOException {
        String entrada = Dialogo(texto);
        if (entrada != null) {
            entrada = entrada.trim();
            if (entrada.isEmpty()) return null;
        }
        return entrada;
    }

    public static boolean EsNumeroValido(String valorIngresado) {
        if (valorIngresado == null || valorIngresado.isEmpty()) return false;
        boolean puntoDecimalEncontrado = false;
        for (char caracter : valorIngresado.toCharArray()) {
            if (!Character.isDigit(caracter)) {
                if (caracter == '.' && !puntoDecimalEncontrado) {
                    puntoDecimalEncontrado = true;
                } else {
                    return false;
                }
            }
        }
        return Double.parseDouble(valorIngresado) > 0;
    }

    public static String RellenarEspacios(String textoAFormatear, int longitudTotal) {
        return String.format("%1$-" + longitudTotal + "s", textoAFormatear);
    }

    /**
     * Actividad 5.11.5: Carga 20 productos con 5 columnas (incluyendo % IVA en indice 4).
     * Productos de canasta basica exentos tienen "0"; los gravados tienen "16".
     */
    public static String[][] CargarProductos() {
        String[][] catalogoInventario = {
            { "001", "Arroz 1kg",             "35", "10", "0"  },
            { "002", "Azucar 1kg",            "25", "10", "0"  },
            { "003", "Harina 1kg",            "28", "10", "0"  },
            { "004", "Aceite 1L",             "50", "10", "0"  },
            { "005", "Leche 1L",              "35", "10", "0"  },
            { "006", "Huevos 12 unidades",    "45", "10", "0"  },
            { "007", "Fideos 500g",           "20", "10", "0"  },
            { "008", "Sal 1kg",               "15", "10", "0"  },
            { "009", "Pasta de tomate 400g",  "25", "10", "16" },
            { "010", "Atun lata 170g",        "35", "10", "0"  },
            // 10 productos adicionales escalados
            { "011", "Cafe soluble 200g",     "95", "15", "16" },
            { "012", "Frijol negro 1kg",      "42", "20", "0"  },
            { "013", "Jabon de tocador 150g", "22", "25", "16" },
            { "014", "Detergente polvo 1kg",  "48", "12", "16" },
            { "015", "Papel higienico 4pzas", "38", "18", "16" },
            { "016", "Refresco cola 2L",      "36", "24", "16" },
            { "017", "Galletas surtidas 400g","32", "16", "16" },
            { "018", "Avena hojuelas 500g",   "26", "14", "0"  },
            { "019", "Pan de caja blanco",    "44", "10", "0"  },
            { "020", "Cloro botella 1L",      "24", "20", "16" }
        };
        return catalogoInventario;
    }

    /**
     * Actividad 5.11.5: Modificada estrictamente esta funcion base para incluir el 5to atributo (% IVA).
     */
    public static String MostrarProducto(String[] filaProducto) {
        String codigo = RellenarEspacios(filaProducto[0], 6);
        String nombreProducto = RellenarEspacios(filaProducto[1], 28);
        String precioVenta = RellenarEspacios("$" + filaProducto[2], 10);
        String cantidadDisponible = RellenarEspacios(filaProducto[3], 10);
        String porcentajeIva = RellenarEspacios(filaProducto[4] + "%", 8);
        return codigo.concat(nombreProducto + precioVenta + cantidadDisponible + porcentajeIva);
    }

    /**
     * Recorre dinamicamente toda la matriz sin codificar un limite fijo de 10.
     */
    public static String MostrarLista(String[][] catalogoInventario) {
        StringBuilder reporte = new StringBuilder();
        reporte.append(RellenarEspacios("COD", 6))
               .append(RellenarEspacios("PRODUCTO", 28))
               .append(RellenarEspacios("PRECIO", 10))
               .append(RellenarEspacios("STOCK", 10))
               .append(RellenarEspacios("IVA", 8))
               .append("\n--------------------------------------------------------------\n");

        for (int indiceFila = 0; indiceFila < catalogoInventario.length; indiceFila++) {
            String[] filaProducto = catalogoInventario[indiceFila];
            reporte.append(MostrarProducto(filaProducto)).append("\n");
        }
        return reporte.toString();
    }

    public static int BuscarProductoPorCodigo(String codigoBuscado, String[][] catalogoInventario) {
        int posicionFila = -1;
        if (codigoBuscado == null) return -1;
        for (int indiceFila = 0; indiceFila < catalogoInventario.length; indiceFila++) {
            if (catalogoInventario[indiceFila][0].compareTo(codigoBuscado.trim()) == 0) {
                posicionFila = indiceFila;
                break;
            }
        }
        return posicionFila;
    }

    public static void ModificarPrecioProducto(String[][] catalogoInventario) throws IOException {
        System.out.println(MostrarLista(catalogoInventario));
        String codigoBuscado = Leer("Introduce el codigo del producto a modificar");
        if (codigoBuscado == null) {
            System.out.println("Error: Codigo nulo.");
            return;
        }

        int posicionFila = BuscarProductoPorCodigo(codigoBuscado, catalogoInventario);
        if (posicionFila == -1) {
            System.out.println("Error: No existe el codigo '" + codigoBuscado + "'.");
            return;
        }

        System.out.println("\nProducto seleccionado: " + MostrarProducto(catalogoInventario[posicionFila]));
        String nuevoPrecioIngresado = Leer("Introduce el nuevo precio (mayor a 0)");
        if (nuevoPrecioIngresado == null) {
            System.out.println("Error: Precio nulo.");
            return;
        }

        if (EsNumeroValido(nuevoPrecioIngresado)) {
            catalogoInventario[posicionFila][2] = nuevoPrecioIngresado;
            System.out.println("Precio actualizado con exito: " + MostrarProducto(catalogoInventario[posicionFila]));
        } else {
            System.out.println("Error: '" + nuevoPrecioIngresado + "' no es un precio valido (> 0).");
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("==============================================================");
        System.out.println("  CAPITULO 5 - ACTIVIDAD 5.11.5: CATALOGO 20x5 CON IVA");
        System.out.println("==============================================================\n");

        matrizProductos = CargarProductos();
        System.out.println(MostrarLista(matrizProductos));
    }
}
