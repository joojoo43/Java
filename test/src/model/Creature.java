package model;

public class Creature {
	
	private String name;
	private int attackValue;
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
	
	public void attackCreature(Creature creature) {
		creature.hitPoints -= this.attackValue;
		System.out.println(this.name + " greift " + creature.name + " an und erzielt "+ this.attackValue + " Schaden");
		System.out.println( creature.name + " hat noch " + creature.hitPoints + " Lebenspunkte");
		
	}
}

