package basic1;

public class Binomial_coefficient {
	

	
	public static int Bino(int n) {
		int f=1;
		for (int i = 1; i <= n; i++) {
			f=f*i;
		}
		return f;
	}
	
	public static int Bino1(int r) {
		int rf=1;
		for (int i = 1; i <= r; i++) {
			rf=rf*i;
		}
		return rf;
	}
	public static int Bino2(int n,int r) {
		int rn=1;
		int diff=n-r;
		
		for (int i = 1; i <= diff; i++) {
			rn=rn*i;
		}
		return rn;
	}
	
	
	public static void main(String[] args) {
		int n=5;
		int r=2;
	int n1=Bino(n);
		int r1=Bino1(r);
		int rn=Bino2(n,r);
		
		
		int c=n1/(r1*rn);
		System.out.println(c);
		
	}


}
