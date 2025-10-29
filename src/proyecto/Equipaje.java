package proyecto;

public class Equipaje extends Asiento{ // herencia
	String equipaje;

	public Equipaje(Destino destino, String fila, int asiento,String equipaje){
		super(destino, fila, asiento);
		this.equipaje=equipaje;
	
	}
	
	public void mostarInfo() {
		if(equipaje.equals("mochila")) {// sirve para comparar el contenido de dos objetos
	System.out.println(" tu equipaje es una  mochila " );
		}else if(equipaje.equals("valija")) {
			System.out.println(" tu equipaje es una  valija " );
		}
			
		}
	

	
	public String getEquipaje() {
		return equipaje;
	}

	
	public void setEquipaje(String equipaje) {
		this.equipaje = equipaje;
	}
	
}

