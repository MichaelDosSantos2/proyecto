package proyecto;

public class cliente {
String nombre;
int DNI;
public cliente(String nombre, int DNI) {
	super();
	this.nombre = nombre;
	this.DNI = DNI;
}

public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	this.nombre = nombre;
}

public int getDNI() {
	return DNI;
}

 
public void setDNI(int DNI) {
	this.DNI = DNI;
}
	public void mostrarInformacion() {
		System.out.println( " Nombre del cliente " + nombre +  " DNI " + DNI
				);
	}
}

