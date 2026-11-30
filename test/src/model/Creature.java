package model;

public class Creature {
	
	private final String name;
	private final int attackValue;
	private int hitPoints;
	
	public Creature(String name, int attackValue, int hitPoints) {
		this.name = name;
		this.attackValue = attackValue;
		this.hitPoints = hitPoints;
	}
	
	public String getname() {
		return name;
	}
	
	public int getAttackValue() {
		
		return attackValue;
	}
	
	public int getHitPoints() {
		return hitPoints;
	}
	
	public void setHitpoints(int hitPoints) {
		this.hitPoints = hitPoints;
	}
	
	public boolean  attackCreature(Creature creature) {
	
		System.out.println(this.name + " greift " + creature.name + " an und erzielt "+ this.attackValue + " Schaden");

		if(this.attackValue >= creature.hitPoints) {
		 creature.hitPoints = 0;
		 System.out.println(creature.name + " wurde vernichtet");
		 return true;
		}else {
			creature.hitPoints -= this.attackValue;
			System.out.println(creature.name + " hat noch " + creature.hitPoints + " Lebenspunkte");
			return false;
		}
		
	}
	public String toString() { 
		return name + " (" + attackValue + " - " + hitPoints + " )";
	}
}

