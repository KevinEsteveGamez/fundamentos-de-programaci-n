/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo7_04_RegistroYReporteVentas.java
 * Referencia: Capitulo 7 - Secciones 7.19, 7.20, 7.22, 7.23 y 7.24 (Paginas 276-290)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Transferencia de ticket a la matriz historica de ventas (AgregarProductoAVenta,
 * Pagar), consulta del ultimo folio vendido (ObtenerUltimoValorVentas) y reporte tabular
 * (MostrarVenta, MostrarListaVentas).
 */
public class Capitulo7_04_RegistroYReporteVentas {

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

    // Seccion 7.19: AgregarProductoAVenta (Pagina 278)
    public static void AgregarProductoAVenta(String[][] mticket, String[][] mventa, String idticket) {
        int posventas = ObtenerUltimaPosicion(mventa);
        int posticket = ObtenerUltimaPosicion(mticket);
        for (int i = 0; i <= posticket; i++) {
            if (mticket[i][0] != null) {
                posventas++;
                mventa[posventas][0] = idticket;
                mventa[posventas][1] = mticket[i][0];
                mventa[posventas][2] = mticket[i][1];
                mventa[posventas][3] = mticket[i][2];
                mventa[posventas][4] = mticket[i][3];
            }
        }
    }

    // Seccion 7.20: Pagar (Pagina 281)
    public static void Pagar(String idticket, String[][] mventa, String[][] mticket) {
        int posventas = ObtenerUltimaPosicion(mventa);
        int post = ObtenerUltimaPosicion(mticket);
        if ((posventas + post) < 100) {
            AgregarProductoAVenta(mticket, mventa, idticket);
        } else {
            System.out.println("Desbordamiento de Memoria de ventas");
        }
    }

    // Seccion 7.22: ObtenerUltimoValorVentas (Pagina 285)
    public static String ObtenerUltimoValorVentas(String[][] ventas) {
        int ultimaposicion = ObtenerUltimaPosicion(ventas);
        String ultimoValor = "000";
        if (ultimaposicion >= 0) {
            ultimoValor = ventas[ultimaposicion][0];
        }
        return ultimoValor;
    }

    // Seccion 7.23: MostrarVenta (Pagina 287)
    public static String MostrarVenta(String[] venta) {
        String idticket = RellenarEspacios(venta[0], 6);
        String codigo = RellenarEspacios(venta[1], 5);
        String producto = RellenarEspacios(venta[2], 30);
        String precio = RellenarEspacios(venta[3], 10);
        String cantidad = RellenarEspacios(venta[4], 10);
        return idticket.concat(codigo + producto + precio + cantidad);
    }

    // Seccion 7.24: MostrarListaVentas (Pagina 289)
    public static String MostrarListaVentas(String[][] ventas) {
        int posventas = ObtenerUltimaPosicion(ventas);
        String salida = "";
        for (int ciclo = 0; ciclo <= posventas; ciclo++) {
            String[] venta = {
                ventas[ciclo][0], ventas[ciclo][1], ventas[ciclo][2],
                ventas[ciclo][3], ventas[ciclo][4]
            };
            String cadena = MostrarVenta(venta);
            salida = salida.concat(cadena + "\n");
        }
        return salida;
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("  CAPITULO 7 (7.19 - 7.24): PAGO Y REPORTE DE VENTAS");
        System.out.println("==================================================================");
        String[][] ventas = new String[100][5];
        String[][] ticket1 = new String[20][4];
        ticket1[0] = new String[] { "001", "Arroz 1kg", "35", "2" };
        ticket1[1] = new String[] { "004", "Aceite 1L", "50", "1" };

        Pagar("001", ventas, ticket1);
        System.out.println("Ultimo ticket vendido: " + ObtenerUltimoValorVentas(ventas));
        System.out.println("Listado historico de ventas:\n" + MostrarListaVentas(ventas));
    }
}
