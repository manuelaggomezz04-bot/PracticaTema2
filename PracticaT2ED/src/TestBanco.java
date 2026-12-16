

public class TestBanco {
	/**
	 * Clase principal para probar las operaciones de clientes y cuentas.
	 */
	private static final double SALDO_INICIAL = 100.0;
	private static final double IMPORTE_TRANSFERENCIA = 50.0;
	private static final double IMPORTE_RIFA = 100.0;
	private static final double IMPORTE_HACIENDA = 30.0;
	/**
	 * Metodo principal de ejecucion del programa.
	 * @param args Argumentos de linea de comandos
	 */

	public static void main(String[] args) {
		//Crea a los clientes
		Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
		Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez", "Calle Sol, 4");

		Cuenta cuentaAntonio = new Cuenta(48151, SALDO_INICIAL, antonio);
		Cuenta cuentaBeatriz = new Cuenta(62342, SALDO_INICIAL, beatriz);

		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		cuentaBeatriz.transferir(cuentaAntonio, IMPORTE_TRANSFERENCIA);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		cuentaAntonio.ingresar(IMPORTE_RIFA);
		cuentaBeatriz.retirar(IMPORTE_HACIENDA);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		cuentaAntonio.transferir(cuentaBeatriz, IMPORTE_TRANSFERENCIA);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
	}

	public static void mostrarSaldos(Cuenta c1, Cuenta c2) {
		c1.mostrarSaldo();
		c2.mostrarSaldo();
	}
}