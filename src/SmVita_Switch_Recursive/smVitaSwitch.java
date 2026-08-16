package SmVita_Switch_Recursive;
import java.util.Scanner;

public class smVitaSwitch {

	public static void main(String[] args) {
	
			Scanner sc =new Scanner(System.in);
			System.out.println("enter a number");
			int num=sc.nextInt();
			System.out.println("Enter your choice");
			System.out.println("1. square");
			System.out.println("2. Cube");
			System.out.println("3. exit");
int n=sc.nextInt();
switch(n){
case 1: int square=num*num;
System.out.println(square);
break;

case 2:int Cube=num*num*num;
System.out.println(Cube);
break;

case 3:System.out.println("exit from code"); 
	break;
	
default: System.out.println(("Invalid choice"));
	
}
	}

}
