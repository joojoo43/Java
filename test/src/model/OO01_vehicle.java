package model;

public class OO01_vehicle {
	
	private  String make;
	private  String model;
	private double speedInKmh;
	private static int numberOfVehicles;
	

	public OO01_vehicle(String make, String model) {
		this.make = make;
		this.model = model;
		OO01_vehicle.numberOfVehicles++;
	}
	
	public String getModel() {
		return model;
	}
	public String getMake() {
		return make;
	}
	
	public double getSpeedInKmh() {
		return speedInKmh;
	}
	
	public static int getNumberOfVehicles() {
		return OO01_vehicle.numberOfVehicles;
	}
	
	public void accelerate(int valueInKmh) {
		speedInKmh += valueInKmh;
		System.out.println(toString() + " beschleunigt auf " + speedInKmh + " km/h");
		
	}
	
	public void brake(int valueInKmh) {
		speedInKmh = valueInKmh;
		System.out.println(toString() + " bremst auf " + speedInKmh + "km/h ab");
	}
	
	public String toString() {
		return make + " " + model;
	}
}
