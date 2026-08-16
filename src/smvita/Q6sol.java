package smvita;

import java.util.Scanner;

public class Q6sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the Principle");
		int x=sc.nextInt();
		System.out.println("enter the Intrest");
		int y=sc.nextInt();
		System.out.println("enter the years");
		int z=sc.nextInt();
		
		int SI=(x*y*z)/100;
		System.out.println(SI);
		
	}
}
