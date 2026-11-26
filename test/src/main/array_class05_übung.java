package main;
import java.util.ArrayList;
import java.util.Scanner;
public class array_class05_übung {
	
	public static void main(String[] args){

	ArrayList<String> todo = new ArrayList<>();
	Scanner scanner = new Scanner(System.in);
	
	boolean weiter = true;
	
	System.out.println("Optionen");
	System.out.println("1: Aufgabe hinzufügen");
	System.out.println("2: Aufgabe löschen");
	System.out.println("3: Aufgabe ausgeben");
	System.out.println("4: Beenden");
	System.out.println();
	
	
	do {
		System.out.println("Was möchtest du tun?");
		int feedback = scanner.nextInt();
		if(feedback == 1) {
			System.out.print("Gib bitte die Aufgabenbeschreibung ein: ");
			scanner.nextLine();
			String task =scanner.nextLine();
			todo.add(task);		
		}else if(feedback == 2) {
			System.out.print("Gib bitte ein, welche Aufgabe gelöscht werden soll: ");
			int index =scanner.nextInt();
			todo.remove(index);
		}else if(feedback == 3) {
			System.out.println();
			System.out.println("Aufgaben");
			for(int i = 0; i < todo.size(); i++) {
					System.out.println(i + ": " + todo.get(i));
			}
		}else{
			weiter = false;
			break;
		}
		
	}while(weiter);
	
	}
}
