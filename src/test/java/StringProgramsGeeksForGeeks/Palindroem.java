package StringProgramsGeeksForGeeks;

public class Palindroem {

	public static void main(String[] args) {
		String str1= "Geeks";
        String reverse ="";
        for(int i=str1.length()-1;i>=0;i--){
            reverse = reverse + str1.charAt(i);
        }
        System.out.println(reverse);
        if(reverse.equalsIgnoreCase(str1)){
            System.out.println("Given string is palindrome");
        }else{
            System.out.println("Given string is not palindrome");
        }
	}

}
