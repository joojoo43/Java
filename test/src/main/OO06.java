package main;

import model.Creature;

public class OO06 {

	 public static void main(String[ ] args) {
		 
		 Creature creature1 = new Creature("Pikachu", 5, 15);
		 Creature creature2 = new Creature("Evoli", 4, 20);
		 
		 creature1.attackCreature(creature2);
		 creature1.attackCreature(creature2);
		 creature2.attackCreature(creature1);
		 creature2.attackCreature(creature1);
		 
	 }
}
