package strings;

public class Repetative {

	
		    public static void main(String[] args) {
		        String input = "madam";

		                                                          // Converting to character array
		        
		        char[] chars = input.toCharArray();

		                                                          //     array to store character counts
		        int[] count = new int[256]; 

		                       // first loop  to Count number  of each character
		        for (char c : chars) {
		            count[c]++;
		        }

		                                                   //  Find first character with count 1
		        for (char c : chars) {
		            if (count[c] == 1) {
		                System.out.println("First non-repeated character: " + c);
		                return;
		            }
		        }    
               System.out.println("no non-repeated character is found");
		    }	
	}