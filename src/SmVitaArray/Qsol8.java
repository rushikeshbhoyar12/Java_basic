package SmVitaArray;

import java.util.Scanner;

// Accept data in a4*4 matrix and check if it is a magic square or not.     
public class Qsol8 {

	public static void main(String[] args) {
		  int[][] arr = new int[4][4];
	        System.out.println("Enter the 16 number");
			Scanner sc=new Scanner(System.in);
	        for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr[0].length; j++) {
					arr[i][j]=sc.nextInt();
				}
			}

	            // Sum of first row
	            int magicSum = 0;

	            for (int j = 0; j < 4; j++) {
	                magicSum = magicSum + arr[0][j];
	            }

	            boolean isMagic = true;

	            // Check rows
	            for (int i = 0; i < 4; i++) {
	                int rowSum = 0;

	                for (int j = 0; j < 4; j++) {
	                    rowSum = rowSum + arr[i][j];
	                }

	                if (rowSum != magicSum) {
	                    isMagic = false;
	                    break;
	                }
	            }

	            // Check columns
	            if (isMagic) {
	                for (int j = 0; j < 4; j++) {
	                    int colSum = 0;

	                    for (int i = 0; i < 4; i++) {
	                        colSum = colSum + arr[i][j];
	                    }

	                    if (colSum != magicSum) {
	                        isMagic = false;
	                        break;
	                    }
	                }
	            }

	            // Check main diagonal
	            if (isMagic) {
	                int diagonal1 = 0;

	                for (int i = 0; i < 4; i++) {
	                    diagonal1 = diagonal1 + arr[i][i];
	                }

	                if (diagonal1 != magicSum) {
	                    isMagic = false;
	                }
	            }

	            // Check second diagonal
	            if (isMagic) {
	                int diagonal2 = 0;

	                for (int i = 0; i < 4; i++) {
	                    diagonal2 = diagonal2 + arr[i][3 - i];
	                }

	                if (diagonal2 != magicSum) {
	                    isMagic = false;
	                }
	            }

	            // Result
	            if (isMagic) {
	                System.out.println("It is a Magic Square.");
	            } else {
	                System.out.println("It is not a Magic Square.");
	            }

	            sc.close();
	        

	}

}
