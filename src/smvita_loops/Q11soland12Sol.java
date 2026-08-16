package smvita_loops;

import java.util.Scanner;

public class Q11soland12Sol {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int start=sc.nextInt();
	
	
	System.out.println("enter end ");		
	int end=sc.nextInt();
	for (int i = start; i <= end; i++) {
		if(i%2==0) {
			System.out.println(i);
		}
	}
	System.out.println();
	for (int i = start; i <= end; i++) {
		if(i%2!=0) {
			System.out.println(i);
		}
	}
}
}
