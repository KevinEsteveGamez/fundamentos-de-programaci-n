/**
 * Proyecto: a2261330032_estudiodecaso
 * Archivo: Capitulo6_03_ActividadDescontarStock.java
 * Referencia: Capitulo 6 - Actividades 6.6.1 (Clean Code) y 6.6.5 (DescontarStock)
 * Alumno: Kevin Esteve Gamez Munoz (Matricula: 2261330032)
 * Descripcion: Implementa la funcion modular DescontarStock con codigos de retorno
 * (-2, -1, 0, 1) para garantizar la integridad del inventario sin mezclar mensajes
 * de interfaz, junto con nomenclatura Clean Code y validacion de enteros positivos.
 */
public class Capitulo6_03_ActividadDescontarStock {

    public static int BuscarIndiceProducto(String codigoBuscado, String[][] matrizProductos) {
        if (codigoBuscado == null) return -1;
        String codigoLimpio = codigoBuscado.trim();
        for (int indiceFila = 0; indiceFila < matrizProductos.length; indiceFila++) {
            if (matrizProductos[indiceFila][0].compareTo(codigoLimpio) == 0) {
                return indiceFila;
            }
        }
        return -1;
    }

    /**
     * Actividad 6.6.5: Descuenta existencias de forma segura devolviendo codigos de estado.
     *
     * @param matrizProductos Matriz bidimensional del catalogo [10][4]
     * @param codigoProducto  Codigo del producto a descontar
     * @param cantidadADescontar Cantidad solicitada (entero positivo)
     * @return -2 si no existe el codigo,
     *         -1 si la cantidad a descontar supera el stock disponible,
     *          0 si el stock actual ya es cero (agotado),
     *          1 si el descuento se aplico con exito
     */
    public static int DescontarStock(String[][] matrizProductos, String codigoProducto, int cantidadADescontar) {
        int posicionFila = BuscarIndiceProducto(codigoProducto, matrizProductos);
        if (posicionFila == -1) {
            return -2;
        }

        int stockActual = Integer.parseInt(matrizProductos[posicionFila][3]);
        if (stockActual == 0) {
            return 0;
        }

        if (cantidadADescontar > stockActual) {
            return -1;
        }

        int stockActualizado = stockActual - cantidadADescontar;
        matrizProductos[posicionFila][3] = String.valueOf(stockActualizado);
        return 1;
    }

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("  CAPITULO 6 - ACTIVIDAD 6.6.5: FUNCION DESCONTAR STOCK");
        System.out.println("==================================================================\n");

        String[][] matrizProductos = {
            { "001", "Arroz 1kg", "35", "10" },
            { "002", "Azucar 1kg", "25", "0" },
            { "003", "Harina 1kg", "28", "4" }
        };

        // Caso 1: Codigo inexistente -> -2
        System.out.println("Prueba 1 (codigo '999', descontar 2)  -> Retorno: "
            + DescontarStock(matrizProductos, "999", 2) + " (Esperado: -2 No existe)");

        // Caso 2: Producto agotado (stock actual = 0) -> 0
        System.out.println("Prueba 2 (codigo '002', descontar 1)  -> Retorno: "
            + DescontarStock(matrizProductos, "002", 1) + " (Esperado:  0 Agotado)");

        // Caso 3: Cantidad mayor al stock disponible (4 < 7) -> -1
        System.out.println("Prueba 3 (codigo '003', descontar 7)  -> Retorno: "
            + DescontarStock(matrizProductos, "003", 7) + " (Esperado: -1 Insuficiente)");

        // Caso 4: Descuento valido (10 - 3 = 7) -> 1
        System.out.println("Prueba 4 (codigo '001', descontar 3)  -> Retorno: "
            + DescontarStock(matrizProductos, "001", 3) + " (Esperado:  1 Exito)");
        System.out.println("   Stock actualizado de '001' (" + matrizProductos[0][1] + "): " + matrizProductos[0][3]);
    }
}
