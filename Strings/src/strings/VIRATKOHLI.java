package strings;

public class VIRATKOHLI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="virat kohli";
		String[] str=name.split(" ");
		for(String word:str) {
			System.out.print(" ");
for(int ch=word.length()-1;ch>=0;ch--) {
			System.out.print(word.charAt(ch));
		}

	}}

}
