package smvita;

public class Q1sol {
	
	
	public static void Swap1() {
		int a=10,b=20;
		//sol 1
//		a=a+b;//30
//		b=a-b;//10
//		a=a-b;//20
//		System.out.println(a+" "+b);
		
		//sol 2
//		a=a*b;
//		b=a/b;
//		a=a/b;
//		System.out.println(a+" "+b);
		
		//sol3
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println(a+" "+b);
	}

	public static void main(String[] args) {
		Swap1();
	}
}
