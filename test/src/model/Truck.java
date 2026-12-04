package model;
import main.Engine;
public final class Truck extends Vehicle{

	private final int cargo;
	private boolean isTransformed;
	
	public Truck(String make, String model, Engine engine, int cargo) {
		super(make, model, engine);
		this.cargo = cargo;
	}
	
	public int getCargo() {
		return cargo;
	}
	
	public boolean isTransformed() {
		return isTransformed;
	}
	
	public void transform() {
		
		if(isTransformed) {
			System.out.println(getMake() + getModel() + " verwandelt sich in einen Autobot");
		}else{System.out.println(getMake() + getModel() + " verwandelt sich in einen Lastwagen zurück"); 
		}
		isTransformed = !isTransformed;
	}
	
	public String toString() {
		return getMake() + getModel() + " (" + getEngine().getDescription()  + ", "+ getCargo() + "t)";
		}
}
