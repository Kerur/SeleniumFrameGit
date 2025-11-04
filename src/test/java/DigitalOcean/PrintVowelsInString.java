package DigitalOcean;

import StringPrograms.ConvertArrayStringToArrayList;

public class PrintVowelsInString {

	public static void main(String[] args) {
		String str="FHUUTFDRdhgyugu";
		char[] strArr = str.toLowerCase().toCharArray();
		for(int i=0;i< strArr.length;i++) {
			if(strArr[i]== 'a' || strArr[i]== 'e'||strArr[i]== 'o'||strArr[i]== 'i' ||strArr[i]== 'u') {
				System.out.println(strArr[i]);
			}
		}

	}

}
