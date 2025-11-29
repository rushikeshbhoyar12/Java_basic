package basic1;

public class JavaBreak {
    public static void main(String[] args) {
        for(int n=1; n<=20; n++) {
            if(n%2 == 0) {
                System.out.println(n);
                if (n == 12) {
                    break;
                }
            }
        }
        System.out.println("-------");
        int i=0;
        while(i<10) {
        	i++;
        	if(i==4) {
        		System.out.println("yess");
        		break;
        	}
        	System.out.println(i);
        	
        }
        System.out.println("---------");
        int k=0;
        do {
        	k++;
        	if(k==6) {
        		System.out.println("done");
        		break;
        	}
        	System.out.println(k);
        }while(k<10);
    }
}
