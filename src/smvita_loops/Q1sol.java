package smvita_loops;

import java.util.Scanner;

public class Q1sol {

	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 10 numbers");
		int sum=0;
		for (int i = 0; i < 10; i++) {
			
			int m= sc.nextInt();
			sum=sum+m;
		}
		System.out.println(sum);
	}
}
