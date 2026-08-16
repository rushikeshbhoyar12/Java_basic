package SmVitaArray;

import java.util.Scanner;

public class Q5sol {
	 public static void main(String[] args) {
	        int[][] arr = new int[3][3];
	        System.out.println("Enter the number");
			Scanner sc=new Scanner(System.in);
	        for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr[0].length; j++) {
					arr[i][j]=sc.nextInt();
				}
			}
	        System.out.println("Enter the number for second array");
	        int[][] arr1 = new int[3][3];
	        for (int i = 0; i < arr1.length; i++) {
				for (int j = 0; j < arr1[0].length; j++) {
					arr1[i][j]=sc.nextInt();
				}
			}
	     

	        int[][] result = new int[3][3];

	        for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr.length; j++) {
	                result[i][j] = 0;
	                
	   
	                    result[i][j] = arr[i][j] + arr1[i][j];
	          
	                System.out.printf("%d \t ", result[i][j]);
	            }
	            System.out.println(); // To move to the next line after each row
	        }
	    }
}
