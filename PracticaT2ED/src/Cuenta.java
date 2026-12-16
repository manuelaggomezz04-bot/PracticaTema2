

public class Cuenta {
	/**
	 * Representa una cuenta bancaria asociada a un cliente.
	 */
	public int numeroCuenta;
	public double saldo;
	public Cliente cliente;
	/**
	 * Constructor por defecto de Cuenta.
	 */

	public Cuenta() {
		numeroCuenta = 0;
		saldo = 0.0;
		cliente = null;
	}

	public Cuenta(int numeroCuenta, double saldo, Cliente cliente) {
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.cliente = cliente;
	}

	public void mostrarSaldo() {
		System.out.println("La cuenta de " + cliente.nombre + " tiene " + saldo + " euros.");
	}

	public void ingresar(double cantidad) {
		saldo = saldo + cantidad;
		System.out.println("Ingreso de " + cantidad + " euros.");
	}

	public void retirar(double cantidad) {
		saldo = saldo - cantidad;
		System.out.println("Retirada de " + cantidad + " euros.");
	}

	public void transferir(Cuenta destino, double cantidad) {
		retirar(cantidad);
		destino.ingresar(cantidad);
		System.out.println("Transferencia de " + cantidad + " euros.");
	}
}