package enhancedCode;

import java.util.Arrays;

public class ReverseEachWordinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String [] str= {"apple","mango"};
		
		for(int i=0;i<str.length;i++)
		{
			String word=str[i];
			String rev="";
			for(int j=word.length()-1;j>=0;j--)
			{
				rev=rev+word.charAt(j);
			}
		   
			str[i]=rev;
		}
		
		System.out.println(Arrays.toString(str));
		
	}

}
