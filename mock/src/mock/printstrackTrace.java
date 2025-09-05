package mock;

import java.util.Scanner;

public class printstrackTrace {

	public static void main(String[] args) {
System.out.println("MS");
Scanner sc=new Scanner(System.in);
System.out.println("Enter two positive integer");
int  a=sc.nextInt();
int  b=sc.nextInt();
try {
	int c=a/b;
	System.out.println(c);
}catch(ArithmeticException e) {
	e.printStackTrace();
}
System.out.println("ME");
	
}

	}


