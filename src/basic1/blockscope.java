package basic1;

public class blockscope {

	public static void main(String[] args) {
		int p=10;
		{
		
		 
		int s=1;
		System.out.println(p);
		System.out.println(s);
		}
		// System.out.println(s)//block scope give error 
		 System.out.println(p);
	}
	 
}
