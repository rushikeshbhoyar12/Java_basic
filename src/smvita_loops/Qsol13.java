package smvita_loops;

import java.util.Scanner;

public class Qsol13 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int num=sc.nextInt();
		int fact=1;
	for (int i = 1; i <=num; i++) {
		
			for (int j = 1; j <=i; j++) {
				fact=fact*j;
			}
			System.out.println(fact);
		fact=1;
		}
	}

}
