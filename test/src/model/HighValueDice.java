package model;
import java.util.Random;
public class HighValueDice  extends Dice{
	public HighValueDice(int id){
		super(id);
	}	
	
	public void rollTheDice() {
		Random random = new Random();
		int value = random.nextInt(4,7);
		
	}
}
