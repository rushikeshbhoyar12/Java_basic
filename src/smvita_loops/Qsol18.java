package smvita_loops;

import java.util.Scanner;

public class Qsol18 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int n=sc.nextInt();
	System.out.println("enter the number divisible by");
	int m=sc.nextInt();
	for (int i = 1; i <= n; i++) {
		if(i%m==0) {
			System.out.print(i+" ");
			if(i%2==0) {
				System.out.println("even");
			}
			else {
				System.out.println("odd");
			}
		}
		
	}
	
}
}
