package string;

public class Immutable {
	public static void main(String[] args) 
	{
		String name="navin";
		name=name+"reddy";
		System.out.println("hello"+name);
		
		String s1="Navin";
		String s2="Navin";
		String s3=new String("Python");
		String s4=new String("Python");//store ata new adress
		System.out.println(s1==s2);	//check address //true
		System.out.println(s1.equals(s2));//check value//true
		System.out.println(s3.equals(s4));//check value//true
		System.out.println(s3==s4);//check address //false
	}
}
