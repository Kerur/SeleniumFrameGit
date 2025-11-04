package StringPrograms;

public class SubString {
	public static void main(String[] arg) {
		//declaring 2 strings
		String s1="Keerti";
		String s2="VidyaSagar";
		//adding and storing that string into s1
		s1 = s1 + s2;
		
		s2 = s1.substring(0, s1.length()-s2.length());
		s1 = s1.substring(s2.length());
				System.out.println("String1 "+ s1);
		System.out.println("String2 "+ s2);
	}

}
