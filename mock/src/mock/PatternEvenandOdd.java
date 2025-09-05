package mock;

public class PatternEvenandOdd {
	    public static void main(String[] args) {
	        int n=79;
	        for (int i = 1; i <= n; i++) {
	        	int even=2;
		        int odd=1;
	            for (int j = 1; j <= i; j++) {
	                if (i % 2 == 0) {
	                    System.out.print(even + " ");
	                    even+=2;
	                } else {
	                    System.out.print(odd + " ");
	                    odd+=2;
	                }
	            }
	            System.out.println();
	        }

	    }
	
}
