/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo7_03_RemoverYEliminarTicket.java
 * Referencia: Capitulo 7 - Secciones 7.16, 7.17, 7.18 y 7.21 (Paginas 267-284)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Demostracion unitaria de eliminacion y remocion de partidas en el ticket
 * (RemoverProductoTicket, EliminarProductoTicket) y devolucion al inventario (DevolucionTicket).
 */
public class Capitulo7_03_RemoverYEliminarTicket {

    public static int ObtenerUltimaPosicion(String[][] matriz) {
        int ultimaPosicion = -1;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null && !matriz[i][0].isEmpty()) {
                ultimaPosicion = i;
            }
        }
        return ultimaPosicion;
    }

    public static int ExisteProducto(String codigo, String[][] vproductos) {
        int enc = -1, pos = 0, tam = vproductos.length;
        for (int ciclo = 0; ciclo < tam; ciclo++) {
            if (vproductos[ciclo][0].compareTo(codigo.trim()) == 0) enc = pos;
            pos++;
        }
        return enc;
    }

    // Seccion 7.16: RemoverProductoTicket (Pagina 269 - corregido aliasing de fila al desplazar)
    public static void RemoverProductoTicket(String[][] mticket, int pos) {
        int tam = ObtenerUltimaPosicion(mticket);
        if (tam > pos) {
            for (int i = pos; i < tam; i++) {
                mticket[i] = mticket[i + 1];
            }
            mticket[tam] = new String[4];
        } else {
            mticket[pos] = new String[4];
        }
    }

    // Seccion 7.17: EliminarProductoTicket (Pagina 272)
    public static void EliminarProductoTicket(String[][] mticket, int pos) {
        int cantidad = Integer.parseInt(mticket[pos][3]);
        if (cantidad > 1) {
            mticket[pos][3] = String.valueOf(cantidad - 1);
        } else {
            RemoverProductoTicket(mticket, pos);
        }
    }

    // Seccion 7.21: DevolucionTicket (Pagina 283)
    public static void DevolucionTicket(String[][] mticket, String[][] mproductos) {
        int posmticket = ObtenerUltimaPosicion(mticket);
        for (int pos = 0; pos <= posmticket; pos++) {
            String codigo = mticket[pos][0];
            int posp = ExisteProducto(codigo.trim(), mproductos);
            if (posp > -1) {
                int cant = Integer.parseInt(mticket[pos][3]) + Integer.parseInt(mproductos[posp][3]);
                mproductos[posp][3] = String.valueOf(cant);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("  CAPITULO 7 (7.16 - 7.21): REMOVER Y DEVOLVER PRODUCTOS");
        System.out.println("==================================================================");
        String[][] productos = {
            { "001", "Arroz 1kg", "35", "8" },
            { "002", "Azucar 1kg", "25", "9" },
            { "003", "Harina 1kg", "28", "10" }
        };
        String[][] ticket = new String[10][4];
        ticket[0] = new String[] { "001", "Arroz 1kg", "35", "2" };
        ticket[1] = new String[] { "002", "Azucar 1kg", "25", "1" };

        System.out.println("Antes de eliminar fila 1 (Azucar x1): filas = " + (ObtenerUltimaPosicion(ticket) + 1));
        EliminarProductoTicket(ticket, 1);
        System.out.println("Despues de eliminar fila 1: filas = " + (ObtenerUltimaPosicion(ticket) + 1));

        DevolucionTicket(ticket, productos);
        System.out.println("Despues de DevolucionTicket sobre 001 (x2), stock 001 = " + productos[0][3]);
    }
}
