package SmVitaArray;

import java.util.Scanner;

//.1) Accept 5 numbers in an array, accept a number from the user and check if given number is there in an array or not     
public class Q1sol {

	public static void main(String[] args) {
		int arr[]=new int[5];
		System.out.println("Enter the number");
		Scanner sc=new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		
		int a=9;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]==a) {
				System.out.println("Is in array");
			}
			
		}
		
		
	}

}
