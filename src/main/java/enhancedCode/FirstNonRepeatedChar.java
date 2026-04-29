package enhancedCode;

public class FirstNonRepeatedChar {

	public static void main(String[] args) {
		
		String str="swiss";
		char result='\0';
		
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(str.indexOf(ch)==str.lastIndexOf(ch))
			{
				result=ch;
				break;
			}
		}
		if(result!='\0')
		{
			System.out.println("Element found: "+result);
		}
		else
		{
			System.out.println("Element Not found");
		}

	}

}
