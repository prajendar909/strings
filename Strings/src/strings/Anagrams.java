package strings;

import java.util.Arrays;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String s1="earth";
	String s2="heart";
	 char[] s1Array = s1.toCharArray();
     char[] s2Array = s2.toCharArray();
     Arrays.sort(s1Array);
      Arrays.sort(s2Array);
      if(Arrays.equals(s1Array,s2Array)){
    	  System.out.println("both are Anagrams");
      }
      else {
    	  System.out.println("both are not anagrams");
      }

	}

}
