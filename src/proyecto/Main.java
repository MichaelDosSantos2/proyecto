package proyecto;
import java .util.Scanner;
public class Main {

	
	public static  cliente cli;
	private static Asiento variab;
	private static Equipaje vari;
	private static Check var;
	private static String destino;

	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
System.out.println("Este programa simula la venta de pasaje de una aerilinea");
System.out.println(" y la interaccion de 2 personas. una agente de viajes quie va a manipular el programa");
System.out.println("y la otra persona es el cliente (futuro pasajero)");
System.out.println("-------------------------------------------------------");
System.out.println("-------------------------------------------------------");
System.out.println("-------------------------------------------------------");
System.out.println("(CIELNTE) buen dia  vengo a retirar mi pasaje que me gane en un sorteo");
System.out.println(" (AGENTE DE VIAJE) buen dia estos son los destinos que entran en este sorteo ");
System.out.println("-------------------------------------------------------");
System.out.println("-------------------------------------------------------");
System.out.println("acontinuacion le mostraremos un menu con los destinos predeterminados");
System.out.println("que rigen para este sorteo");
String[]des = new String[4];
des[0]= "Italia";
des[1]="Francia";
des[2]="Rusia";
des[3]="Chile";
int i= 1;
do {
	
	
	System.out.println("menu");
	System.out.println(" 1) Italia");
	System.out.println(" 2) Francia");
	System.out.println(" 3) Rusia"); 
	System.out.println(" 4) Chile");
	System.out.println("-----------------");
	System.out.println("-----------------");
	System.out.println("Despues de haber elejido el destino presione 5 para continuamos con otros datos");
	
	i =sc .nextInt();
	
	
	switch(i){
	 
case 1 :
	System.out.println("Destino "  + des[0]  );
	break;
case 2:
	System.out.println( "Destino "  + des[1] );
	break;
case 3:
	System.out.println("Destino "  +  des[2] );
	break;
case 4 :
	System.out.println("Destino "  + des[3] );
	break;
case 5:
	System.out.println("nombre del cliente");
		String nombre = sc.next();
		System.out.println("DNI del cliente");
		int DNI =sc.nextInt();
		cliente cli =new cliente(nombre,DNI );
		cli.mostrarInformacion();
		System.out.println("----------------------------");
		System.out.println("----------------------------");
	System.out.println("fila designada (una letra)");
	String fila =sc.next();
	System.out.println("Asiento designado designada (un numero)");
	int asiento= sc.nextInt();
	Asiento asi = new Asiento( null, fila, asiento);
	Asiento variab= asi;
	asi.mostarInfo();
	System.out.println("----------------------------");
	System.out.println("----------------------------");
	System.out.println("que tipo de equipaje lleva ?( mochila o valija)");
	String equipaje = sc.next();
	
	Equipaje equip = new Equipaje(null, equipaje, 0, null);
		 
	int mochila = 0;
	int valija= 1;	 
		if(mochila<= valija) {
		System.out.println(" tu equipaje es una " + equipaje);
	}else {
		System.out.println(" tu equipaje es una " + equipaje);
	}
		System.out.println("----------------------------");
		System.out.println("----------------------------");
		Check check =new Check(equip, DNI);
		Equipaje vari = equip;
		Check var= check;
		check.mostarInfo();
	break;
case 6:
	System.out.println(" salir de planilla ");
	break;
	
	default:
		System.out.println(" numero no valido vuelva a intentar");
	break;
	}		
	
	
}while( i!=6);// como poder salir de planilla o volver a intentarlo (i!=6)
	
	
	
	System.out.println("su voleto de avion fue realizado con exito ");
	
	System.out.println("Datos personales ");
	cli.mostrarInformacion();
	System.out.println("destino " + des[i]);
	System.out.println("su asiento designado es " );
	Asiento asi ;
	variab.mostarInfo();
	System.out.println("tu equipaje es " );
	Equipaje equip ;
	vari.mostarInfo();
	System.out.println("tu numero de check-in es " );
	Check check ;
	var.mostarInfo();
	System.out.println("gracias por elegirnos que tenga un hermoso viaje");
	}
}
	



	

	
	


		
		
	


