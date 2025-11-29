package basic1;

public class Method_scope {
	public void name() {
		int i=45;
		System.out.println(i);  
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println(s);//give error because assignment done after
		int s=1;
		System.out.println(s);
//System.out.println(i);//cant use outside of method_scope
	}

}
