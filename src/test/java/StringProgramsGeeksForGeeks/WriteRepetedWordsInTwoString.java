package StringProgramsGeeksForGeeks;

import java.util.HashSet;
import java.util.Set;

public class WriteRepetedWordsInTwoString {

	public static void main(String[] args) {
		String str1 = "Java is a programming language";
        String str2 = "Python is also a programming language";
        
        String[] arr1 = str1.toLowerCase().split(" ");
        String[]  arr2 = str2.toLowerCase().split(" ");
        
        Set<String> set = new HashSet<>();
        Set<String> repeatedWords = new HashSet<>();
        
        //adding first string array into set
        
        for(String word:arr1) {
        	set.add(word);
        }
        
        //check repeated words
        for(String word:arr2) {
        	if(set.contains(word)) {
        		repeatedWords.add(word);
        	}
        	
        }
        System.out.println("Repeated (Common) Words:");
    	for(String word:repeatedWords) {
    		System.out.println(word);
    	}
	}

}
