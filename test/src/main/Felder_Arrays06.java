package main;

public class Felder_Arrays06 {
 public static void main(String[] args) {
	 
	 int[][] array= {{5, 8, 2, 7},{9, 6, 10, 8},{10, 2, 7, 5},{1, 9, 5, 4}};
	 int[][] output= new int[array.length][2];

	 
	 for(int i = 0; i<array.length; i++){
		int min = array[i][0];
		int max = array[i][0];
		for(int j =0; j<array[i].length; j++) {
			max = (array[i][j] > max) ? array[i][j] : max;
			min = (array[i][j] < min) ? array[i][j] : min;
		}
		output[i][0] = min;
		output[i][1] = max;
	 }
	 System.out.println("MIN - MAX");
	 for (int i =0; i <output.length; i++) {
		 System.out.println(output[i][0] + " - " + output[i][1]);
	 }
	 
	 
 }
}
