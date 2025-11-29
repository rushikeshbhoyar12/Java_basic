package array;



public class pass_by_value_pass_by_reference {

	public static void update(int marks[],int nonchangable) {
		nonchangable=10;
		for(int i=0;i<marks.length;i++) {
			marks[i] =marks[i]+1;
		}
		  
	}
	public static void main(String[] args) {
		int marks[]= {99,98,97};//pass by reference
		//any change in function will change when called 
		//array use pass by refrence 
		int nonchangable=5;//pass by value
		//any change in function will not change when called 
		update(marks,nonchangable);
		for(int i=0;i<marks.length;i++) {
			System.out.print(marks[i]+" "+nonchangable);
		}
		System.out.println();
		
	}
}
