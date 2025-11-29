package basic1;

public class SwitchCase {
	 public static void main(String[] args) {
	        String day = "Wednesday";
	        switch (day) {
	         case "Sunday","Saturday":
	           System.out.println("Today is Sunday");
	           break;
	          //case "Sunday","Saturday"-> System.out.println("Today is Sunday");
	           //above no need to use "break"
	           //but if use "->"all case should use it otherwise give error
	           case "Monday":
	            System.out.println("Today is Monday");
	            break;
	          case "Tuesday":
	            System.out.println("Today is Tuesday");
	            break;
	          case "Wednesday":
	            System.out.println("Today is Wednesday");
	            break;
	          case "Thursday":
	            System.out.println("Today is Thursday");
	            break;
	          case "Friday":
	            System.out.println("Today is Friday");
	            break;
	           default:
	        	   System.out.println("nothing");
	         
	        }
	    }
}
