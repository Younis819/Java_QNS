package strings;

import java.util.HashSet;

public class DuplicateCharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//first method
	/*	String str="programming";
		HashSet <Character> hs=new HashSet<Character>();
		for(int i=0;i<str.length();i++)
		{
			if(hs.add(str.charAt(i))==false)
			{
				System.out.println(str.charAt(i));
			}
		} */
		
		//2nd method
		String str="programming";
		char[] arr=str.toCharArray();
	
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j] && arr[i]!='0')
				{
					System.out.println(arr[i]);
					arr[j]='0';
				
				}
			}
		}

	}

}
