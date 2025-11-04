package StringPrograms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertArrayStringToArrayList {
	 public static void main(String[] args) {
         String str1 = "While returning this function returns true if the thread upon which it is called is still running. It returns false otherwise";
	     String[] strArry = str1.split(" ");
	     ArrayList<String> newStringArray = new ArrayList<>();
	     for(String s : strArry)
	     {
	    	 newStringArray.add(s);
	    	 
	     }
	     System.out.print(newStringArray);
	     //newStringArray.stream().
	 }
}
