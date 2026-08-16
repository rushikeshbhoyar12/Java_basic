package SmVita_Switch_Recursive;

import java.util.Scanner;

public class Q3sol {
	static int r=0;
	public static void DCH(int n) {
	
		
		if(n==0) {
			return ;
		}
		
		DCH(n/16);
		int r=n%16;
if(r<10) {
	System.out.println(r);
}else {
	System.out.print((char)('A'+(r-10)));
}
		
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int n=sc.nextInt();
		DCH(n);
		

	}
}
