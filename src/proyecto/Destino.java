package proyecto;

public class Destino {
cliente cliente; // composicion
String destino;
String salida;
public Destino(cliente cliente, String destino, String salida) {
	super();
	this.cliente = cliente;
	this.destino = destino;
	this.salida = salida;
}

public cliente getCliente() {
	return cliente;
}

public void setCliente(cliente cliente) {
	this.cliente = cliente;
}

public String getDestino() {
	return destino;
}

public void setDestino(String destino) {
	this.destino = destino;
}

public String getSalida() {
	return salida;
}

public void setSalida(String salida) {
	this.salida = salida;
}
void mostrarInfo() {
System.out.print(" datos del Cliente " + cliente + " salida desde  " + salida + " destino " + destino);
}
}