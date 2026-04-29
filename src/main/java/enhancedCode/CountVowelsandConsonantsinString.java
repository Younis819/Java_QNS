package enhancedCode;

public class CountVowelsandConsonantsinString {

	public static void main(String[] args) {
		
		String str="Abcdefghijklmnopqrstuvwxyz".toLowerCase();
		int vcount=0;
		int ccount=0;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
		
			if("aeiou".indexOf(ch)!=-1)
			{
				vcount++;
			}
			else
			{
				ccount++;
			}
		}
		System.out.println("vcount: "+vcount+" ccount: "+ccount);

	}

}
