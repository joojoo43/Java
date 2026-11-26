package main;
import model.OO01_vehicle;
public class OO01 {
	
	public static void main(String[] args) {
		
	System.out.println("Anzahl Fahrzeuge: " + OO01_vehicle.getNumberOfVehicles());
		
		
	OO01_vehicle vehicle = new OO01_vehicle("Porsche", "991", Engine.ELECTRO);
	OO01_vehicle vehicle1 = new OO01_vehicle("Porsche", "991", Engine.DIESEL);
	OO01_vehicle vehicle2 = new OO01_vehicle("Man", "TGX", Engine.GAS);
	OO01_vehicle vehicle3 = new OO01_vehicle("Opel", "Zafira Life", Engine.GAS);
		
	System.out.println(vehicle.toString());
	System.out.println(vehicle1.toString());
	System.out.println(vehicle2.toString());
	System.out.println(vehicle3.toString());
	
	
	System.out.println("Anzahl Fahrzeuge: " + OO01_vehicle.getNumberOfVehicles());
	
	}

}
