package smvita_loops;

import java.util.Iterator;
import java.util.Scanner;

public class Q5sol {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no");
		 int a=sc.nextInt();
		 
		 for (int i = 1; i <=10; i++) {
			int mult=a*i;
			System.out.println(mult);
		}
		
		
	}
}
