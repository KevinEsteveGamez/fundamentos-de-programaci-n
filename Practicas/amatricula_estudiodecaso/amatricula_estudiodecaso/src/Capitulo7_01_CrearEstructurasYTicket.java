/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo7_01_CrearEstructurasYTicket.java
 * Referencia: Capitulo 7 - Secciones 7.2, 7.3, 7.4, 7.5 y 7.6 (Paginas 228-239)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Inicializacion de matrices de ventas y ticket (CrearVenta, CrearTicket),
 * consulta de ultimo ticket (UltimoTicket), busqueda en ticket (ExisteTicketCodigo) e
 * insercion o incremento de productos (InsertarProductoTicket).
 */
public class Capitulo7_01_CrearEstructurasYTicket {

    static int tamventas = 100;

    public static int ObtenerUltimaPosicion(String[][] matriz) {
        int ultimaPosicion = -1;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null && !matriz[i][0].isEmpty()) {
                ultimaPosicion = i;
            }
        }
        return ultimaPosicion;
    }

    // Seccion 7.2: CrearVenta (Pagina 229)
    public static String[][] CrearVenta() {
        return new String[tamventas][5];
    }

    // Seccion 7.3: UltimoTicket (Pagina 230)
    public static String UltimoTicket(int pos, String[][] mventa) {
        String idticket = "000";
        if (pos > -1) {
            idticket = mventa[pos][0];
        }
        return idticket;
    }

    // Seccion 7.4: CrearTicket (Pagina 232)
    public static String[][] CrearTicket() {
        return new String[20][4];
    }

    // Seccion 7.5: ExisteTicketCodigo (Pagina 234)
    public static int ExisteTicketCodigo(String[][] mticket, String codigo) {
        int enc = -1;
        int pos = ObtenerUltimaPosicion(mticket);
        System.out.println(" buscando " + codigo + " tamano arreglo " + pos);
        for (int ciclo = 0; ciclo <= pos; ciclo++) {
            if (mticket[ciclo][0].compareTo(codigo.trim()) == 0) {
                enc = ciclo;
                return enc;
            }
        }
        return enc;
    }

    // Seccion 7.6: InsertarProductoTicket (Pagina 239)
    public static boolean InsertarProductoTicket(String[][] mticket, String[] datos, int tamticket) {
        boolean sucedio = true;
        int posticket = ObtenerUltimaPosicion(mticket);
        int enc = ExisteTicketCodigo(mticket, datos[0]);
        if (enc > -1) {
            System.out.println("ya existe el producto en el ticket lo incrementare");
            int cantidadactual = Integer.parseInt(mticket[enc][3]);
            mticket[enc][3] = String.valueOf(cantidadactual + 1);
        } else if (posticket < tamticket - 1) {
            posticket++;
            mticket[posticket][0] = datos[0];
            mticket[posticket][1] = datos[1];
            mticket[posticket][2] = datos[2];
            mticket[posticket][3] = datos[3];
            System.out.println("Insertando No existe el producto en el ticket");
        } else {
            sucedio = false;
        }
        return sucedio;
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("  CAPITULO 7 (7.2 - 7.6): ESTRUCTURAS DE VENTA Y TICKET");
        System.out.println("==================================================================");
        String[][] ventas = CrearVenta();
        String[][] ticket = CrearTicket();
        System.out.println("Ultimo ticket inicial: " + UltimoTicket(ObtenerUltimaPosicion(ventas), ventas));

        InsertarProductoTicket(ticket, new String[] { "001", "Arroz 1kg", "35", "1" }, 20);
        InsertarProductoTicket(ticket, new String[] { "001", "Arroz 1kg", "35", "1" }, 20);
        InsertarProductoTicket(ticket, new String[] { "004", "Aceite 1L", "50", "1" }, 20);

        System.out.println("Filas ocupadas en ticket: " + (ObtenerUltimaPosicion(ticket) + 1));
        System.out.println("Fila 0: " + ticket[0][0] + " - " + ticket[0][1] + " x" + ticket[0][3]);
        System.out.println("Fila 1: " + ticket[1][0] + " - " + ticket[1][1] + " x" + ticket[1][3]);
    }
}
