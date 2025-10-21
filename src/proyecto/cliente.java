package proyecto;

public class cliente {
String nombre;
int DNI;
public cliente(String nombre, int dNI) {
	super();
	this.nombre = nombre;
	DNI = dNI;
}

public String getNombre() {
	return nombre;
}
/**
 * @param nombre the nombre to set
 */
public void setNombre(String nombre) {
	this.nombre = nombre;
}

public int getDNI() {
	return DNI;
}

 
public void setDNI(int dNI) {
	DNI = dNI;
}
	void mostarInfo() {
		System.out.println("Nombre del cliente " + nombre +  " DNI " + DNI);
	}
}

