package basic1;

public class dec_to_binary {
	
	public static void decnum(int n) {
		int bin =0;
		int pow=0;
		int mybin=n;
		while(n>0) {
			 int remainder=n%2;
			 bin=bin+(remainder*(int)Math.pow(10, pow));
			 pow++;
			 n=n/2;
			 
		 }
		System.out.println(mybin +" "+ bin);
		 
		
	}

	public static void main(String[] args) {
	   decnum(7);	 
	}
}
