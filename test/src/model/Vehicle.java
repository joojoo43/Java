package model;
import main.Engine;

public abstract class Vehicle {
	
	private final String make;
	private final String model;
	protected double speedInKmh;
	private  final Engine engine;
	private static int numberOfVehicles;
	

	public Vehicle(String make, String model, Engine engine) {
		this.make = make;
		this.model = model;
		Vehicle.numberOfVehicles++;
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
		return Vehicle.numberOfVehicles;
	}
	
	public final void accelerate(int valueInKmh) {
		speedInKmh += valueInKmh;
		System.out.println(toString() + " beschleunigt auf " + speedInKmh + " km/h");
		
	}
	
	public final void brake(int valueInKmh) {
		speedInKmh = valueInKmh;
		System.out.println(toString() + " bremst auf " + speedInKmh + "km/h ab");
	}
	
	public abstract String toString();
}
