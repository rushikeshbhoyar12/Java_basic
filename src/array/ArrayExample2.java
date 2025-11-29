package array;

//The value of any element within the array can be changed by referring to its index number.



public class ArrayExample2 {
    public static void main(String[] args) {
        //creating array objects
        String[] cities = {"Delhi", "Mumbai", "Lucknow", "Pune", "Chennai"};

        cities[2] = "Bangalore";
        System.out.println(cities[2]);
        
        System.out.println("======");
        for(String x:cities) {
        	System.out.println(x);
        }
    }
}