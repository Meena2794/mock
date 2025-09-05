package mock;

public class ReverseSamePosition {
public static void main(String[] args) {
	String s="All the best";
	String[] str=s.split(" ");
	String rev="";
	for(int i=0;i<str.length;i++) {
		String temp=str[i];
		for(int j=temp.length()-1;j>=0;j--) {
			rev+=temp.charAt(j);
			
		}
		rev+=" ";	
	}
	System.out.println(rev);
}
}
