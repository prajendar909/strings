/*Count Vowels and Consonants

Input: "Hello World"

Output: Vowels = 3, Consonants = 7 */

package Session;

public class Vowels {
public static void main(String[] args) {
	int count=0;
	String input="hello world";
	String vowels="aeiou";
	for(int i=0;i<input.length()-1
			;i++) {
		if(input.charAt(i).contains(vowels)) {
			count++;
		}
		System.out.println(count);
	}
}


}
