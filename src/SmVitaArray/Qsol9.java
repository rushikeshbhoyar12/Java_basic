package SmVitaArray;

import java.util.Scanner;

public class Qsol9 {
	 public static void main(String[] args) {

	        int[][] arr = new int[3][3];

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter 9 numbers:");

	        // Accept matrix
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                arr[i][j] = sc.nextInt();
	            }
	        }

	        // Row-wise total
	        System.out.println("Row wise total:");

	        for (int i = 0; i < 3; i++) {
	            int rowTotal = 0;

	            for (int j = 0; j < 3; j++) {
	                rowTotal = rowTotal + arr[i][j];
	            }

	            System.out.println("Row " + (i + 1) + " = " + rowTotal);
	        }

	        // Column-wise total
	        System.out.println("Column wise total:");

	        for (int j = 0; j < 3; j++) {
	            int columnTotal = 0;

	            for (int i = 0; i < 3; i++) {
	                columnTotal = columnTotal + arr[i][j];
	            }

	            System.out.println("Column " + (j + 1) + " = " + columnTotal);
	        }

	        sc.close();
	    }
}
