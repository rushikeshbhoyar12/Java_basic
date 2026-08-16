package SmVita_Switch_Recursive;

import java.util.Scanner;

//Convert the given number to Binary using recursion.
public class Qsol2 {
	static int r=0;
	public static void DCB(int n) {
	
		
		if(n==0) {
			return ;
		}
		
		DCB(n/2);
		System.out.print(n%2);
		
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int n=sc.nextInt();
		DCB(n);
		

	}

}
