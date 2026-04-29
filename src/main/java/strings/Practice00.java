package strings;
import java.util.*;

public class Practice00 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="programming";
		int count=0;
		HashSet<Character> hs=new HashSet<Character>();
		for(int i=0;i<str.length();i++)
		{
			if(hs.add(str.charAt(i))==false)
			{
				count++;
				System.out.println(str.charAt(i));
			}
		}
		System.out.println(count);
	}

}
