/**
 * Calcula el importe final de las compras de una tienda.
 * Aplica descuentos segun el tipo de cliente, el recargo por
 * envio urgente a domicilio y el IVA general.
 *
 * @author samue
 * @version 1.0
 */
public final class FacturacionTienda {

    /** Codigo que identifica a un cliente jubilado. */
    private static final int TIPO_JUBILADO = 2;
    /** Codigo que identifica a un cliente estudiante. */
    private static final int TIPO_ESTUDIANTE = 1;
    /** Factor multiplicador del IVA general (21 por ciento). */
    private static final double IVA = 1.21;
    /** Coste en euros del envio urgente a domicilio. */
    private static final double GASTOS_ENVIO = 4.95;
    /** Descuento para jubilados (15 por ciento). */
    private static final double JUBILADO = 0.15;
    /** Descuento para estudiantes (10 por ciento). */
    private static final double ESTUDIANTE = 0.10;
    /** Codigo que identifica a un cliente VIP */
    private static final int TIPO_VIP = 3;
    /** Descuento para los clientes VIP */
    private static final double VIP = 0.20;

    /**
     * Constructor privado, la clase solo tiene metodos estaticos
     * y no debe instanciarse.
     */
    private FacturacionTienda() {
        // Clase de utilidad: no se instancia
    }

    /**
     * Ejecuta una prueba de funcionamiento con datos de ejemplo
     * y muestra el importe total por consola.
     *
     * @param args argumentos de linea de comandos (no se usan)
     */
    public static void main(final String[] args) {
        // Prueba de funcionamiento:
        // precioBase = 100.0, unidades = 2,
        // tipoCliente = 1 (estudiante), conEnvio = true
        double resultado = calcularImporteTotal(100.0, 2, 1, true);
        System.out.println("Importe total a pagar: " + resultado);
    }

    /**
     * Calcula el importe final que debe pagar un cliente.
     * Aplica el descuento segun el tipo de cliente, el recargo
     * por envio urgente si procede y el IVA.
     *
     * @param precioBase precio unitario del producto en euros
     * @param unidades numero de unidades compradas
     * @param tipoCliente 1 = estudiante, 2 = jubilado,
     *        otro valor = sin descuento
     * @param conEnvio true si se anade el envio urgente
     * @return importe total a pagar con IVA incluido
     */
    public static double calcularImporteTotal(final double precioBase,
            final int unidades, final int tipoCliente,
            final boolean conEnvio) {
        double subtotal = precioBase * unidades;

        // Descuento segun tipo de cliente
        subtotal = aplicarDescuento(tipoCliente, subtotal);

        // Recargo por gastos de envio urgente a domicilio
        subtotal = aplicarGastosEnvio(conEnvio, subtotal);

        // Impuesto general indirecto
        double total = aplicarIVA(subtotal);

        return total;
    }

    /**
     * Aplica el IVA general al importe recibido.
     *
     * @param subtotal importe sin IVA en euros
     * @return importe con el IVA incluido
     */
    private static double aplicarIVA(final double subtotal) {
        return subtotal * IVA;
    }

    /**
     * Suma los gastos de envio urgente si el pedido los incluye.
     *
     * @param conEnvio true si el cliente ha pedido envio urgente
     * @param subtotal importe actual en euros
     * @return subtotal con los gastos de envio sumados si procede
     */
    private static double aplicarGastosEnvio(final boolean conEnvio,
            double subtotal) {
        if (conEnvio) {
            subtotal = subtotal + GASTOS_ENVIO;
        }
        return subtotal;
    }

    /**
     * Aplica el descuento correspondiente al tipo de cliente.
     *
     * @param tipoCliente 1 = estudiante, 2 = jubilado,
     *        otro valor = sin descuento
     * @param subtotal importe antes del descuento en euros
     * @return subtotal con el descuento aplicado
     */
    private static double aplicarDescuento(final int tipoCliente,
            final double subtotal) {
        if (tipoCliente == TIPO_ESTUDIANTE) {
            subtotal = subtotal - (subtotal * ESTUDIANTE);
        } else if (tipoCliente == TIPO_JUBILADO) {
            subtotal = subtotal - (subtotal * JUBILADO);
        } else if (tipoCliente == TIPO_VIP) {
        	subtotal = subtotal - (subtotal * VIP);
        }
        return subtotal;
    }
}