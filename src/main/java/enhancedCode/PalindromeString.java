package enhancedCode;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	/*	String str="madam";
		String revStr="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			revStr=revStr+str.charAt(i);
		}
		
		boolean status=str.equals(revStr);
		System.out.println(status);   */
		
		/*
		 * Even shorter(best performance)
		 */
        String str="madam";
        String rev=new StringBuilder(str).reverse().toString();
        boolean status=str.equals(rev);
        System.out.println(status);
        
	}

}
