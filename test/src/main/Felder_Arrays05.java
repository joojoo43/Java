package main;
import java.util.ArrayList;
import java.util.Scanner;
public class Felder_Arrays05 {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		ArrayList<String> tasks = new ArrayList<>();
		
	 System.out.println("Optionen");
	 System.out.println("1. Aufgabe hinzufügen");
	 System.out.println("2. Aufgaben löschen");
	 System.out.println("3. Aufgaben ausgeben");
	 System.out.println("4: Beenden");
	 System.out.println();
	 
	 int befehl;
	 boolean weiter = true; 
	 String task;
	 int index;
	 
	do{
		System.out.print("Was möchtest Du tun?: ");
		befehl = scanner.nextInt();
		
		if(befehl == 1) {
			System.out.print("Gib bitte die Aufgabenbeschreibung ein: ");
			scanner.nextLine();
		task = scanner.nextLine();
		tasks.add(task);

		}else if(befehl == 2) {
			System.out.print("Gib bitte ein, welche Aufgabe gelöscht werden soll: ");
			index = scanner.nextInt();
			tasks.remove(index);

		}else if(befehl == 3) {
			System.out.println();
			System.out.println("Aufgaben");
			for(int i = 0; i < tasks.size(); i++) {
				System.out.println(i + " : " + tasks.get(i));
			}
			System.out.println();
	
		}else {
			weiter = false;

		}
		
	}while(weiter);
}
}