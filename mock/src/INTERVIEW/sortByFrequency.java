package INTERVIEW;

import java.util.Collections;

public class sortByFrequency {public static void main(String[] args) {
    String input="Java is great and java is powerful";
    String[] arr=input.split(" ");
    for(int i=0;i<arr.length;i++){
    	int count=1;
        for(int j=i+1;j<arr.length;j++){
            if(arr[i].equals(arr[j])){
                count++;
                arr[i]="@";
            }}
        if(count>=1 && arr[i]!="@" ){
//        	Collections.sort(arr[i]);
          System.out.println(arr[i]+"==>"+count);

            }
    }
}

}
