package Session;

public class Duplicate {
	
	    public static void main(String[] args) {
	        String str = "programming";
	        String result = "";

	        for (int i = 0; i < str.length(); i++) {
	            char current = str.charAt(i);

	            // Check if character is already in result
	            boolean alreadyExists = false;
	            for (int j = 0; j < result.length(); j++) {
	                if (result.charAt(j) == current) {
	                    alreadyExists = true;
	                    break;
	                }
	            }

	            // If not found, add to result
	            if (!alreadyExists) {
	                result += current;
	            }
	        }

	        System.out.println("After removing duplicates: " + result);
	    }
	}



