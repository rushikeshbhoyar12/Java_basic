package array;

public class ArrayExample {
	public static void main(String[] args) {
        //creating array objects
        String[] cities = {"Delhi", "Mumbai", "Lucknow", "Pune", "Chennai"};
        int[] num = new int[5];
        num[0]=12;
        num[1]=13;
        num[2]=14;
        num[3]=13;
        num[4]=16;

        System.out.println("Number of Cities: " + cities.length);
        //System.out.println("Length of Num List: " + numbers.length);
        for(int i=0; i<cities.length;i++) {
        	System.out.println(cities[i]);
        	
        }
        System.out.println("---");
        for(int u=cities.length-1;u>-1;u--) {
        	System.out.println(cities[u]);
        	
        } 
        System.out.println("---");
        for(String arr:cities) {
        	System.out.println(arr);
        }
    }
}
