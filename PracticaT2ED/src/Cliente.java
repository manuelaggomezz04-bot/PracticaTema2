

public class Cliente {
	public String dni;
	public String nombre;
	public String direccion;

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

	public void mostrarCliente() {
		System.out.println("DNI: " + dni);
		System.out.println("Nombre: " + nombre);
		System.out.println("Direccion: " + direccion);
	}
}