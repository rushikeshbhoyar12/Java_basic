package array;
//Accessing array elements
//Array elements can be accessed using indexing. In java, indexing starts from 0 rather than 1.
public class ArrayExample1 {
	public static void main(String[] args) {
        //creating array objects
        String[] cities = {"Delhi", "Mumbai", "Lucknow", "Pune", "Chennai"};
        int[] numbers = {25,93,48,95,74,63,87,11,36};

        //accessing array elements using indexing
        System.out.println(cities[3]);
        System.out.println(numbers[2]);
        System.out.println(cities.length);
        
    }
}
