package model;
import java.util.Random;
public class Dice {
	
	Random random = new Random();
	
	private int id;
	protected int value;
	
	public Dice(int id) {
		this.id = id;
		rollTheDice();
	}
	public int getId() {
		return id;
	}
	public int getValue() {
		return value;
	}
	
	public void rollTheDice() {
		value = random.nextInt(1, 7);
	}
}
