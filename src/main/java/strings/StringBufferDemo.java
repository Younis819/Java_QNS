package strings;

public class StringBufferDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*	StringBuffer sb=new StringBuffer("Java");
		sb.append("world");
		sb.insert(0,"Hello");
		sb.replace(5, 8,"IT");
		sb.delete(5, 7);
		sb.reverse();
		System.out.println(sb); */
		
		//Check if a String is a Palindrome
		String str="madam";
		StringBuffer sb=new StringBuffer(str);
		String revString=sb.reverse().toString();
		
		if(str.equals(revString)) {
			
			System.out.println("Palindrome String");
		}
		else {
			System.out.println("Not a Palindrome String");
		}
		
		//Remove Vowels from a String Using StringBuffer
		
		String txt="Java programming";
		StringBuffer sbu=new StringBuffer(txt);
		
		for(int i=0;i<=sbu.length()-1;i++) {
			
			if(sbu.charAt(i)=='a' ||sbu.charAt(i)=='i' ||sbu.charAt(i)=='e'||sbu.charAt(i)=='o'||sbu.charAt(i)=='u')
			{
				sbu.deleteCharAt(i);
			}
		}
		System.out.println(sbu);
		
    //Insert a Word at a Given Position
		String lan="I Love Java";
		StringBuffer cod=new StringBuffer(lan);
		cod.insert(7, "Coding ");
		System.out.println(cod);
		
	//count the words in a string
		String sent="This is a Automation session";
		String[] arr=sent.split(" ");
		int count=0;
		for(String s:arr)
		{
			count++;
		}
		
		System.out.println(count);
		
		
	}

}
