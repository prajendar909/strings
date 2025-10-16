package strings;
public class Split {
	
	    public static void main(String[] args) {
	    	
	        String s = "this is java programming";
	        
	        String[] p = s.split(" ");
	        StringBuilder result = new StringBuilder();  // StringBuilder here!

	        for (String word : p) {
	            if (word.length() > 0) {                 // to check word is not empty
	                result.append(Character.toUpperCase(word.charAt(0))); 
	               result.append(word.substring(1));
	                result.append(" ");
	            }
	        }

	        System.out.println(result);
	    }
	}

	
	

