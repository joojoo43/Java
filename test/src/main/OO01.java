package main;
import model.TravelAgency;
import model.Vehicle;

import model.Car;
import model.Truck;
import model.Rental;
public class OO01 {
	
	public static void main(String[] args) {
		TravelAgency travelAgency = new TravelAgency("Reisebüro Schmidt");
		
	//System.out.println("Anzahl Fahrzeuge: " + Vehicle.getNumberOfVehicles());
		
		
	Car car1 = new Car("Porsche", "991", Engine.DIESEL, 4);
	Car car2 = new Car("Porsche", "991", Engine.DIESEL, 6);
	Truck truck1= new Truck("Man", "TGX", Engine.GAS, 23);
	
    Rental rental = new Rental("Fahrzeugvermietung Ravensburg");
    travelAgency.addPartner(rental);
 
    rental.addAllVehicles(car1, car2, truck1);
	//rental.transformAllTrucks();

	System.out.println(travelAgency.toString());
	
	
	//System.out.print(rental.toString());
	
	
//	System.out.println("Anzahl Fahrzeuge: " + Vehicle.getNumberOfVehicles());
//	car1.accelerate(50);
//	truck1.transform();
//	car1.doATurboBoost();
//	truck1.transform();
	
	}

}
