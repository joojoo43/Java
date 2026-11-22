package main;
import java.util.Scanner;
import java.util.Random;
public class Schleifen_Loops05 {
 public static void main(String[] args) {
	 
	 Scanner sc = new Scanner(System.in);
	 Random random = new Random();
	 
	 int tipp;
	 int gesuchteZahl = random.nextInt(1, 100);
	 int zähler = 0;
	 boolean weiter = true;
	 System.out.print("Gib bitte Deinen Tipp ein: ");
	 tipp = sc.nextInt();
	boolean gleicheZahl =  false;
	if(tipp == gesuchteZahl) {
		gleicheZahl = true;
	}else {
	while( !gleicheZahl && weiter) {
		
		if(tipp < gesuchteZahl) {
			System.out.println("Leider falsch, die gesuchte Zahl ist größer");
			System.out.print("Möchtest du nochmals raten(true/false)?:");
			weiter = sc.nextBoolean();
			if(weiter) {
			System.out.print("Gib bitte Deinen Tipp ein: ");
			tipp = sc.nextInt();
			zähler ++;
			}else {
				break;
			}
		}else if(tipp >gesuchteZahl) {
			System.out.println("Leider falsch, die gesuchte Zahl ist kleiner");
			System.out.print("Möchtest du nochmals raten(true/false)?:");
			weiter = sc.nextBoolean();
			if(weiter) {
			System.out.print("Gib bitte Deinen Tipp ein: ");
			tipp = sc.nextInt();
			zähler ++;
			}else {
				break;
			}
		
		}else {
			gleicheZahl = true;
			break;
			}
		}
		
	}
	
	if(weiter) {
	System.out.println("Richtig. Du hast " + zähler + " Versuche benötigt");
	}else {
	System.out.println("Danke fürs Spielen!");
	}
	
 }
}
