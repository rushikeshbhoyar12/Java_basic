package SmVitaArray;

import java.util.Scanner;

///Accept data in a 4*4 matrix and transpose it.     
public class Qsol7 {
	public static void transpose(int[][] arr,int[][] temp) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				temp[j][i]=arr[i][j];
			}
			
		

}
}
		
	
	
	public static void main(String[] args) {
	
	        int[][] arr = new int[4][4];
	        int[][] temp = new int[4][4];
	        System.out.println("Enter the number");
			Scanner sc=new Scanner(System.in);
	        for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr[0].length; j++) {
					arr[i][j]=sc.nextInt();
				}
	}
	        transpose(arr,temp);
			 for (int i = 0; i < arr.length; i++) {
					for (int j = 0; j < arr[0].length; j++) {
						arr[i][j]=temp[i][j];
						System.out.print(arr[i][j]+" ");
					}
					System.out.println();
}
}
}
