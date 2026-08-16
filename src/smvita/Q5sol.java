package smvita;

import java.util.Scanner;

public class Q5sol {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int i=sc.nextInt();
		
		if((i&1)==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
	}

}
