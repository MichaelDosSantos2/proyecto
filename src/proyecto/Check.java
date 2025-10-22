package proyecto;

public class Check {
Equipaje equipaje; //agregacion
int check;
public Check(Equipaje equipaje, int check) {
	super();
	this.equipaje = equipaje;
	this.check = check;
	
}

public Equipaje getEquipaje() {
	return equipaje;
}

public void setEquipaje(Equipaje equipaje) {
	this.equipaje = equipaje;
}

public int getCheck() {
	return check;
}

public void setCheck(int check) {
	this.check = check;
	
}
void mostarInfo() {
	int min = 1;
	int max=9999;
	int aleatorio = (int) (Math.random() * (max - min + 1) + min);
	System.out.println("Entero aleatorio (" + min + "-" + max + "): " + aleatorio);
}
}
