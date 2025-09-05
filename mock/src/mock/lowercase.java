package mock;

public class lowercase {
public static void main(String[] args) {
	String s="i am tester";
	String[] s1=s.split(" ");
	for(int i=0;i<s1.length;i++){
	String word = s1[i];
	for(int j=0;j<word.length();j++) {
		char ch=word.charAt(0);
		if(ch>='a'||ch<='z') {
			System.out.print((ch-=32)+(word.substring(1))+" ");
		break;
			
		}
	}
	}	
}
}
