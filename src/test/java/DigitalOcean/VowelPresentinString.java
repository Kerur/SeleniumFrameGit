package DigitalOcean;

public class VowelPresentinString {

	public static void main(String[] args) {
		System.out.println(stringContainsVowels("Hello"));
		System.out.println(stringContainsVowels("KGHDT"));
	}
	
	public static boolean stringContainsVowels(String str) {
		
		
		return str.toLowerCase().matches(".*[aeiou].*");
		
	}

}
