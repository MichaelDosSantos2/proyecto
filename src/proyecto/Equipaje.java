package proyecto;

public class Equipaje extends Asiento{ // herencia
	String equipaje;
	public Equipaje(Destino destino, String fila, int asiento,String equipaje) {
		super(destino, fila, asiento);
	
	}

	public void mostarInfo() {
		String mochila = null;
		String valija = null;
		if(mochila == valija) {
		System.out.println(" tu equipaje es una " + getEquipaje());
	}else {
		System.out.println(" tu equipaje es una " + getEquipaje());
	}
			
		}
	

	
	public String getEquipaje() {
		return equipaje;
	}

	
	public void setEquipaje(String equipaje) {
		this.equipaje = equipaje;
	}
	
}

