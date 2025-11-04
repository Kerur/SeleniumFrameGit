package StringPrograms;

public class FindCapitalLetters {
	
	
	
	public static void main(String[] arg) {
		System.out.println("Total number of capital letters in string is: " + getCapitalLetters("KeertiVidyaSagarNagalikar"));
	}

	private static int getCapitalLetters(String string) {
		
		int count = 0;
		for(int i=0;i<string.length();i++)
		{
			if(string.charAt(i)>='A' && string.charAt(i)<='Z') {
				System.out.println(string.charAt(i));
				count++;
			}
		}
		return count;
	}

}
