package strings;

public class ReverseWords {
	public static void main(String[] args) {
		  String name = "virat kohli";
	        
	        // Split by space
	        String[] str = name.split(" ");                  // virat
	                                                         // kohli
	         // Print each word
	         for (String word : str) {
	           
	         
	           System.out.print(" ");
	         
	        	for (int ch = word.length() - 1; ch >= 0; ch--) {
					System.out.print(word.charAt(ch));
	        	}   	
	            }     	
	}}
