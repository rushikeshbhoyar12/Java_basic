 package basic1;

public class Type_casting_and_conversion {
//type casting
	public static void main(String[] args) {
		//byte b =257;//byte size can't be more than 127
		byte b =127;
		int a=12;//try value as bigger than 127
		//b=a;//byte size is 8 bits and int is of 32
		b=(byte)a; //give output zero if a value bigger that 127
		//a=b;
		

		System.out.println(b);
		float f=5.6f;
		int x=(int)f;
		System.out.println(x);
		byte m=10;
		byte c=20;
		//byte result=m*c;//10*20=200 where 200 is bigger or out of range
		//so
		int result1=m*c;
		System.out.println(result1);
	}

}
