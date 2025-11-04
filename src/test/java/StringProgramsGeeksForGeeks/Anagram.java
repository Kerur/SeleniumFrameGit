package StringProgramsGeeksForGeeks;

import java.util.Arrays;

public class Anagram {
	public static boolean areAnagram(String str1, String str2) {
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
		System.out.println("str1 length :" + str1);
		System.out.println("str2 length :" + str2);

		// convert to to char Array
		char[] strChar1 = str1.toCharArray();
		char[] strChar2 = str2.toCharArray();

		// get thos elength
		int n1 = strChar1.length;
		int n2 = strChar2.length;
		System.out.println("n1 length :" + n1);
		System.out.println("n2 length :" + n2);

		// compare lengt
		if (n1 != n2)
			return false;
		// sort the arrayt

		Arrays.sort(strChar1);
		Arrays.sort(strChar2);
		for (int i = 0; i < n1; i++) {
			if (strChar1[i] != strChar2[i])
				return false;
		}

		return true;

	}

	public static void main(String[] args) {
		String str1 = "Listen";
		String str2 = "Silent";

		if (areAnagram(str1, str2)) {
			System.out.println("Given two string are Anagram");
		} else {
			System.out.println("Given two string are not Anagram");
		}
	}
}
