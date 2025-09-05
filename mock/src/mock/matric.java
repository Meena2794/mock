package mock;

import java.util.Arrays;

public class matric {
	public static void main(String[] args) {
	
	int a[][]= {{1,3,5},{4,2,6},{7,9,0}};
	int left=0;
	int right=0;
	System.out.println(Arrays.toString(a[0]));
	for (int i = 0; i < a.length; i++) {
        left += a[i][i]; // Elements on the main diagonal have i == j
    }
	 for (int i = 0; i < a.length; i++) {
         right+=a[i][a.length - 1 - i];
     }
	
	 System.out.println(left);
	 System.out.println(right);
	
	}
}
