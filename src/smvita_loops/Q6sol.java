package smvita_loops;

import java.util.Scanner;

public class Q6sol {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no");
		int n=sc.nextInt();
		int a=n;
		 int fact=1;
		 int sp=0;
		while(n>0) {
			int remainder=n%10;
			//System.out.println(remainder);
			for (int i = remainder; i > 0; i--) {
				fact=fact*i;
				
			}
			//System.out.println(fact);
			sp=sp+fact;
			fact=1;
			
			n=n/10;
		}
		if(a==sp) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
		
		
		
	}
}
