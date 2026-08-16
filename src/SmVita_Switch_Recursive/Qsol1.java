// Accept a number from the user and find the factorial of the number using recursion.
package SmVita_Switch_Recursive;

import java.util.Scanner;
public class Qsol1 {
	
	public static int fact(int n) {
		
		if(n == 0 || n == 1) {
			return 1;
		}
		return n * fact(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int n=sc.nextInt();
		System.out.println(fact(n));
	}

}
