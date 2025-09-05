package INTERVIEW;

public class Reversefirsthalf {
	    public static void main(String[] args) {
	        String s= "goodhello";
	        String out="";
	        String res="";
	        for(int i=0;i<s.length()/2;i++){
	            out=s.charAt(i)+out;
	            
	        }
	        System.out.print(out);
	        for(int i=4;i<s.length();i++){
	            res+=s.charAt(i);
	        }
	        
	        System.out.println(res);
	    }
	}

