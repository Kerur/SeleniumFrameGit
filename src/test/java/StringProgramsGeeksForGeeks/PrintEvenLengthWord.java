package StringProgramsGeeksForGeeks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintEvenLengthWord {
	
	public static void main(String[] arg) {
		String s ="i am Geeks for Geeks and a Geek";
		String[] str= s.split(" ");
	
		for(int i=0;i<=str.length-1;i++) {
			int len = str[i].length();
			if(str[i].length()%2 == 0) {
				
				System.out.println(str[i]);
			}
		}
		
		//same above logic by using java stream
		//Arrays.stream(s.split(" ")).filter(b->b.length() % 2 ==0)
		//.forEach(a->System.out.println(a));
	}
	
	

}
