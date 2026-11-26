package model;
import main.Engine;

public class OO01_vehicle {
	
	private final String make;
	private final String model;
	private double speedInKmh;
	private  final Engine engine;
	private static int numberOfVehicles;
	

	public OO01_vehicle(String make, String model, Engine engine) {
		this.make = make;
		this.model = model;
		OO01_vehicle.numberOfVehicles++;
		this.engine = engine;
	}
	
	public String getModel() {
		return model;
	}
	public String getMake() {
		return make;
	}
	
	public Engine getEngine() {
		return engine;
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
		return make + " " + model + " " + engine;
	}
}
