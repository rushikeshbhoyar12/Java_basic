package basic1;
public class JavaContinue {
    public static void main(String[] args) {
        for(int n=1; n<=20; n++) {
            if(n%2 == 0) {
/*                if (n == 12) {
                    continue;
                }*/
            	//with or without continue give same output
            	
                System.out.println(n);
            }
        }
    }
}