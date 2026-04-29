package strings;

import java.util.Arrays;
import java.util.LinkedHashSet;


public class RemoveDuplicateWord {

	public static void main(String[] args) {
		String str="this is a java class and java is very interesting";
		String [] arr=str.split(" ");
		StringBuffer sb=new StringBuffer();
		LinkedHashSet<String> hs=new LinkedHashSet<>(Arrays.asList(arr));
		for(String word:hs)
		{
			sb.append(word+" ");
		}
		
		
		System.out.println(sb);
		

	}

}
