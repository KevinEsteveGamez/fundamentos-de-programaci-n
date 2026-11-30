import java.util.Locale;

/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo7_05_ActividadesCleanCodeYCancelarVenta.java
 * Referencia: Capitulo 7 - Actividades 7.29.1 (Clean Code), 7.29.5 (CancelarVenta)
 * y 7.29.6 (Calculo de IVA por producto) - Paginas 309-314
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 */
public class Capitulo7_05_ActividadesCleanCodeYCancelarVenta {

    public static int ObtenerUltimaPosicion(String[][] matriz) {
        int ultimaPosicion = -1;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null && !matriz[i][0].isEmpty()) {
                ultimaPosicion = i;
            }
        }
        return ultimaPosicion;
    }

    public static int BuscarIndiceProducto(String codigoArticuloVenta, String[][] matrizProductos) {
        if (codigoArticuloVenta == null) return -1;
        String codigoLimpio = codigoArticuloVenta.trim();
        for (int indiceFila = 0; indiceFila < matrizProductos.length; indiceFila++) {
            if (matrizProductos[indiceFila][0] != null
                    && matrizProductos[indiceFila][0].compareTo(codigoLimpio) == 0) {
                return indiceFila;
            }
        }
        return -1;
    }

    public static void DevolucionTicket(String[][] ticketActual, String[][] matrizProductos) {
        int ultimaFilaTicket = ObtenerUltimaPosicion(ticketActual);
        for (int indicePartida = 0; indicePartida <= ultimaFilaTicket; indicePartida++) {
            String codigoArticuloVenta = ticketActual[indicePartida][0];
            int indiceCatalogo = BuscarIndiceProducto(codigoArticuloVenta, matrizProductos);
            if (indiceCatalogo > -1) {
                int cantidadDevuelta = Integer.parseInt(ticketActual[indicePartida][3]);
                int stockActual = Integer.parseInt(matrizProductos[indiceCatalogo][3]);
                matrizProductos[indiceCatalogo][3] = String.valueOf(stockActual + cantidadDevuelta);
            }
        }
    }

    /**
     * Actividad 7.29.5: Abstrae la cancelacion de venta devolviendo existencias
     * al inventario y limpiando por completo todas las celdas de ticketActual.
     */
    public static void CancelarVenta(String[][] ticketActual, String[][] matrizProductos) {
        DevolucionTicket(ticketActual, matrizProductos);
        for (int indiceFila = 0; indiceFila < ticketActual.length; indiceFila++) {
            for (int indiceCol = 0; indiceCol < ticketActual[indiceFila].length; indiceCol++) {
                ticketActual[indiceFila][indiceCol] = null;
            }
        }
    }

    /**
     * Actividad 7.29.6 (auxiliar): Obtiene la tasa de IVA (columna 4) desde matrizProductos.
     */
    public static double ObtenerIva(String codigoArticuloVenta, String[][] matrizProductos) {
        int indiceCatalogo = BuscarIndiceProducto(codigoArticuloVenta, matrizProductos);
        if (indiceCatalogo > -1 && matrizProductos[indiceCatalogo].length >= 5) {
            return Double.parseDouble(matrizProductos[indiceCatalogo][4]) / 100.0;
        }
        return 0.0;
    }

    /**
     * Actividad 7.29.6: Calcula el IVA acumulado articulo por articulo
     * consultando la columna de IVA en la matriz de productos (20x5).
     */
    public static double IvaTicket(String[][] ticketActual, String[][] matrizProductos) {
        double ivatotal = 0.0;
        int ultimaFilaTicket = ObtenerUltimaPosicion(ticketActual);
        for (int indicePartida = 0; indicePartida <= ultimaFilaTicket; indicePartida++) {
            String codigoArticuloVenta = ticketActual[indicePartida][0];
            double precioUnitario = Double.parseDouble(ticketActual[indicePartida][2]);
            double cantidadSolicitadaCliente = Double.parseDouble(ticketActual[indicePartida][3]);
            double iva = ObtenerIva(codigoArticuloVenta, matrizProductos);
            if (iva != 0.0) {
                ivatotal += precioUnitario * cantidadSolicitadaCliente * iva;
            }
        }
        return ivatotal;
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("  CAPITULO 7 - ACTIVIDADES 7.29.1, 7.29.5 Y 7.29.6");
        System.out.println("==================================================================");

        // Matriz 20x5 de muestra (col 4 = porcentaje de IVA)
        String[][] matrizProductos = {
            { "001", "Arroz 1kg", "35", "8", "0" },
            { "009", "Pasta de tomate 400g", "25", "9", "16" }
        };
        String[][] ticketActual = new String[20][4];
        ticketActual[0] = new String[] { "001", "Arroz 1kg", "35", "2" };             // Exento (0%)
        ticketActual[1] = new String[] { "009", "Pasta de tomate 400g", "25", "1" };  // 16% -> 4.00

        double impuestoCalculado = IvaTicket(ticketActual, matrizProductos);
        System.out.printf(Locale.US, "IVA diferenciado del ticket (Act. 7.29.6): $%.2f%n", impuestoCalculado);

        CancelarVenta(ticketActual, matrizProductos);
        System.out.println("Despues de CancelarVenta:");
        System.out.println("  Stock restaurado 001 Arroz 1kg: " + matrizProductos[0][3]);
        System.out.println("  Stock restaurado 009 Pasta 400g: " + matrizProductos[1][3]);
        System.out.println("  Filas activas en ticketActual: " + (ObtenerUltimaPosicion(ticketActual) + 1));
    }
}
