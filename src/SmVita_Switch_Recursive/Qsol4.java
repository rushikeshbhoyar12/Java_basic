package SmVita_Switch_Recursive;

import java.util.Scanner;

public class Qsol4 {
	public static int fact(int n) {
		
		if(n==1 || n==0) {
			return 1;
		}
		return n * fact(n-1);
	}

	public static void main(String[] args) {

			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter the number");
			int n=sc.nextInt();
			for (int i = 1; i <=n; i++) {
				System.out.println(fact(i));
			}
		}
	
}
