package strings;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="I am Java";
	    String words[]=str.split(" ");
	    String rev="";
		
		for(String word:words)
		{
			for(int i=word.length()-1;i>=0;i--)
			{
				rev=rev+word.charAt(i);
			}
			rev=rev+" ";
		}
		System.out.println(rev);
	}

}
