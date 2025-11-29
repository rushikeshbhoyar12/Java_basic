package basic1;

public class IncrementAnddecrement {
	public static void main(String[] args) {
		//Increment
		int i=10;
		
		// Pehel i ki value print hogi increment nhi hogi isliye outPut mein 10 aya 
		//phir dusra bar jab i ki valu print ki tab 11 aya
		
		System.out.println(i++);
		//i+1=i
		System.out.println(i);
	//	System.out.println(++i);
		//goes on incrementing
		System.out.println(i++);
		System.out.println(i);
		System.out.println("=========");
		int k=13;
		//++i pehele i ki valu increment hogi phir output degi
		
		System.out.println(++k);
		System.out.println(k);//ye use nhi bhi kiya toh chalta
		//System.out.println(k++);
		System.out.println("===========");
		
		//Decrement
		int j=12;
		System.out.println(j--);
		//
		//OR
		System.out.println(j);
		System.out.println("=========");
		int l=15;
		System.out.println(--l);	
		
		
		int num1=7;
		num1*=8;
		 int num2=9;
		 num2+=8;
		System.out.println(num1);
		System.out.println(num2);
		}
}


