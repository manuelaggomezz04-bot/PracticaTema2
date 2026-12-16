

public class Cliente {
	/**
	 * Representa un cliente del banco.
	 */
	public String dni;
	public String nombre;
	public String direccion;
	/**
	 * Constructor por defecto de Cliente.
	 */

	public Cliente() {
		dni = "";
		nombre = "";
		direccion = "";
	}

	public Cliente(String dni, String nombre, String direccion) {
		this.dni = dni;
		this.nombre = nombre;
		this.direccion = direccion;
	}
	//Mostrar pantalla

	public void mostrarCliente() {
		System.out.println("DNI: " + dni);
		System.out.println("Nombre: " + nombre);
		System.out.println("Direccion: " + direccion);
	}
}