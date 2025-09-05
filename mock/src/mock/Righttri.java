package mock;

public class Righttri {
public static void main(String[] args) {
	int n=4;
	for(int i=0;i<n;i++) {
		for (int j=1;j<=n-1;j++) {
			if(i<j) {
				System.out.println("* ");
				
			}else {
				System.out.println("  ");
			}
		}
	}
}
}
