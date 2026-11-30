import java.util.Locale;

/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo7_02_CalculosYVisualizacionTicket.java
 * Referencia: Capitulo 7 - Secciones 7.7 a 7.13 (Paginas 242-257)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Calculo de totales parciales (TotalProducto), visualizacion de filas y ticket
 * (MostrarProductoTicket, MostrarTicket), calculo de subtotal, IVA y total (SubTotalTicket,
 * IvaTicket, TotalTicket) y recibo completo de venta (MostrarTicketVenta).
 */
public class Capitulo7_02_CalculosYVisualizacionTicket {

    public static String RellenarEspacios(String dato, int tamano) {
        return String.format("%1$-" + tamano + "s", dato);
    }

    public static int ObtenerUltimaPosicion(String[][] matriz) {
        int ultimaPosicion = -1;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null && !matriz[i][0].isEmpty()) {
                ultimaPosicion = i;
            }
        }
        return ultimaPosicion;
    }

    // Seccion 7.7: TotalProducto (Pagina 243)
    public static String TotalProducto(String precio, String cantidad) {
        double total = Double.parseDouble(precio) * Double.parseDouble(cantidad);
        return String.format(Locale.US, "%.2f", total);
    }

    // Seccion 7.8: MostrarProductoTicket (Pagina 245)
    public static String MostrarProductoTicket(String[][] mticket, int pos) {
        String codigo = RellenarEspacios(mticket[pos][0], 5);
        String producto = RellenarEspacios(mticket[pos][1], 30);
        String precio = RellenarEspacios(mticket[pos][2], 10);
        String cantidad = RellenarEspacios(mticket[pos][3], 5);
        String totalproducto = RellenarEspacios(TotalProducto(mticket[pos][2], mticket[pos][3]), 10);
        return codigo.concat(producto + precio + cantidad + totalproducto);
    }

    // Seccion 7.9: MostrarTicket (Pagina 247)
    public static String MostrarTicket(String[][] mticket) {
        String salida = "";
        int pos = ObtenerUltimaPosicion(mticket);
        for (int ciclo = 0; ciclo <= pos; ciclo++) {
            salida = salida.concat(MostrarProductoTicket(mticket, ciclo) + "\n");
        }
        return salida;
    }

    // Seccion 7.10: SubTotalTicket (Pagina 249)
    public static double SubTotalTicket(String[][] mticket) {
        double subtotal = 0;
        int pos = ObtenerUltimaPosicion(mticket);
        for (int ciclo = 0; ciclo <= pos; ciclo++) {
            subtotal = subtotal + Double.parseDouble(TotalProducto(mticket[ciclo][2], mticket[ciclo][3]));
        }
        return subtotal;
    }

    // Seccion 7.11: IvaTicket (Pagina 252)
    public static double IvaTicket(String[][] mticket) {
        double subtotal = SubTotalTicket(mticket);
        if (subtotal > 0) subtotal = 0.16 * subtotal;
        else subtotal = -1;
        return subtotal;
    }

    // Seccion 7.12: TotalTicket (Pagina 254)
    public static double TotalTicket(String[][] mticket) {
        double total = SubTotalTicket(mticket);
        if (total > 0) total = IvaTicket(mticket) + total;
        return total;
    }

    // Seccion 7.13: MostrarTicketVenta (Pagina 256)
    public static String MostrarTicketVenta(String[][] mticket, String idticket, String fecha) {
        String subtotal = String.format(Locale.US, "%.2f", SubTotalTicket(mticket));
        String iva = String.format(Locale.US, "%.2f", IvaTicket(mticket));
        String total = String.format(Locale.US, "%.2f", TotalTicket(mticket));
        String salida = "Fecha " + fecha + " Ticket No." + idticket;
        salida = salida + "\n" + MostrarTicket(mticket);
        salida = salida + "\n \n El total sin iva " + subtotal;
        salida = salida + "\n el iva total es " + iva;
        salida = salida + "\n el total de la venta fue " + total;
        return salida;
    }

    public static void main(String[] args) {
        String[][] mticket = new String[20][4];
        mticket[0] = new String[] { "001", "Arroz 1kg", "35", "2" };
        mticket[1] = new String[] { "002", "Azucar 1kg", "25", "1" };
        mticket[2] = new String[] { "004", "Aceite 1L", "50", "1" };

        System.out.println("==================================================================");
        System.out.println("  CAPITULO 7 (7.7 - 7.13): TOTALES Y RECIBO DE TICKET");
        System.out.println("==================================================================");
        System.out.println(MostrarTicketVenta(mticket, "001", "29-11-2026"));
    }
}
