package SmVitaArray;

import java.util.Scanner;
// Accept data in two 3*3 matrices and calculate the product of the matrices.  
public class Q6sol {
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
                
                for (int k = 0; k < arr.length; k++) {
	                  //  result[i][j] = result[i][j]+(arr[i][k] * arr1[k][j])
	                	//or
	                    result[i][j] += arr[i][k] * arr1[k][j];
	                }
                System.out.printf("%d \t ", result[i][j]);
            }
            System.out.println(); // To move to the next line after each row
        }
    }
}
