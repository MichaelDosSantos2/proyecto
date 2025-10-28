package proyecto;

public class Asiento {
private static final String Cliente = null;
Destino destino;// asociacion
String fila;
int asiento;
public Asiento(Destino destino, String fila, int asiento) {
	super();
	this.destino = destino;
	this.fila = fila;
	this.asiento = asiento;
	
}

public Destino getDestino() {
	return destino;
}

public void setDestino(Destino destino) {
	this.destino = destino;
}

public String getFila() {
	return fila;
}

public void setFila(String fila) {
	this.fila = fila;
}

public int getAsiento() {
	return asiento;
}

public void setAsiento(int asiento) {
	this.asiento = asiento;
}
void mostarInfo() {
	System.out.println(  " su fila es " + getFila() + " y su asiento es " + getAsiento());
}
}
