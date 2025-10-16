package Session;

public class Cha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            String str="hello";
            int count=0;
            
        //    char[] chars=str.toCharArray();
            for(int i=0;i<str.length();i++) {
           
            	char current = str.charAt(i);
            
            	for(int j=0;j<str.length();j++) {
            	if(str.charAt(j)==current) {
            		count++;
            	}
            //	System.out.println(count);
            }	}
            
        	System.out.println(count);
}

}
