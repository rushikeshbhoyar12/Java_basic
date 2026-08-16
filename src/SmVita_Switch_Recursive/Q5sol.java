package SmVita_Switch_Recursive;

import java.util.Scanner;

public class Q5sol {
public static int hcf(int a,int b) {
	if(b==0) {
		return a;
	}
	
	return hcf(b,a%b);
}
public static int Lcm(int a,int b) {
	if(b==0) {
		return a;
	}
	
	return (a*b)/hcf(b,a%b);
}
	
	public static void main(String[] args) {
		System.out.println("enter two nums");
		Scanner sc =new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(hcf(a,b));
		System.out.println(Lcm(a,b));
	}

}
