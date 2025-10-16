package Session;

public class Duplicat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   String str="programming";
   String result="";
   for(int i=0;i<str.length();i++) {
	   char c=str.charAt(i);
	   
	   for(int j=1;j<str.length();j++) {
		   if(c==str.charAt(j));{
			   break;}
	   }
	 
		   System.out.print(c);
	   }
	   
   }
	}


