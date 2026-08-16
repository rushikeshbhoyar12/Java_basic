package smvita;

import java.util.Scanner;

public class Q3sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int i=sc.nextInt();
		if(i%7==0 && i%3==0 ) {
			System.out.println("three-seven");
		}
		
		else if(i%3==0) {
			System.out.println("Three");
		}
		else if(i%7==0) {
			System.out.println("Seven");
		}
	}
}
