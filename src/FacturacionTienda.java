public final class FacturacionTienda {

	private static final int TIPO_JUBILADO = 2;
	private static final int TIPO_ESTUDIANTE = 1;
	private static final double IVA = 1.21;
	private static final double GASTOS_ENVIO = 4.95;
	private static final double JUBILADO = 0.15;
	private static final double ESTUDIANTE = 0.10;

	private FacturacionTienda() {
		// Clase de utilidad: no se instancia
	}

	public static void main(final String[] args) {
		// Prueba de funcionamiento:
		// precioBase = 100.0, unidades = 2,
		// tipoCliente = 1 (estudiante), conEnvio = true
		double resultado = calcularImporteTotal(100.0, 2, 1, true);
		System.out.println("Importe total a pagar: " + resultado);
	}

	public static double calcularImporteTotal(final double precioBase, final int unidades, final int tipoCliente,
			final boolean conEnvio) {
		double subtotal = precioBase * unidades;

		// Descuento según tipo de cliente:
		subtotal = aplicarDescuento(tipoCliente, subtotal);

		// Recargo por gastos de envío urgente a domicilio
		subtotal = aplicarGastosEnvio(conEnvio, subtotal);

		// Impuesto general indirecto
		double total = aplicarIVA(subtotal);

		return total;
	}

	private static double aplicarIVA(double subtotal) {
		return subtotal * IVA;
	}

	private static double aplicarGastosEnvio(final boolean conEnvio, double subtotal) {
		if (conEnvio) {
			subtotal = subtotal + GASTOS_ENVIO;
		}
		return subtotal;
	}

	private static double aplicarDescuento(final int tipoCliente, double subtotal) {
		if (tipoCliente == TIPO_ESTUDIANTE) {
			subtotal = subtotal - (subtotal * ESTUDIANTE);
		} else if (tipoCliente == TIPO_JUBILADO) {
			subtotal = subtotal - (subtotal * JUBILADO);
		}
		return subtotal;
	}
}