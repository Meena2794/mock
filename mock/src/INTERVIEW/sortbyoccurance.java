package INTERVIEW;

public class sortbyoccurance 
{
	 public static void main(String[] args) 
	 {
	        String input = "Java is great and Java is powerful";
	        String[] arr = input.split(" ");
	        for (int i = 0; i < arr.length; i++) 
	        {
	            if (arr[i].equals("@")) 
	            {   
	                continue;
	            }
	            int count = 1;
	            for (int j = i + 1; j < arr.length; j++) 
	            {
	                if (arr[i].equals(arr[j])) 
	                {
	                    count++;
	                    arr[j] = "@";  
	                }
	            }
	            System.out.println(arr[i] + " ==> " + count);
	           }
	        for( String sort:arr)
            {
                if(input.indexOf(sort)!=input.lastIndexOf(sort)){
                    System.out.println(sort);
        
        }
            }
	}
}