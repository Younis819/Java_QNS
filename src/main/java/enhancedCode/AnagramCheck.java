package enhancedCode;

import java.util.Arrays;

public class AnagramCheck {

	public static void main(String[] args) {
		
		String str1="silent";
	      String str2="listen";
	      
	      if(str1.length()==str2.length())
	      {
	         char [] arr1=str1.toCharArray();
	         char [] arr2=str2.toCharArray();
	         Arrays.sort(arr1);
	         Arrays.sort(arr2);
	         boolean status=Arrays.equals(arr1,arr2);
	      if(status==true)
	      {
	          System.out.println("Anagram");
	      }
	      else
	      {
	          System.out.println("Not Anagram");
	      }
	      }
	      else 
	      {
	          System.out.println("Not Anagram");
	      }
	      		
		
		

	}

}
