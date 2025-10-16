package strings;

public class WhiteSpaces {
	 public static void main(String[] args) {
	        String input = "hello world";
	       
	        for (int i = 0; i < input.length(); i++) {
	            char ch = input.charAt(i);
	            if (ch != ' ') {
	            	 System.out.print(ch);
	            }
	        }

	       
	    }
	
}
