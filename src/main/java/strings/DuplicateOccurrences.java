package strings;
import java.util.*;

public class DuplicateOccurrences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "programmingg";
		
	/*	Map<Character,Integer> hm=new HashMap<>();
		
		for(char ch:str.toCharArray())
		{
			if(ch!=' ')
			{
				hm.put(ch, hm.getOrDefault(ch, 0)+1);
			}
		}
		for(Map.Entry<Character,Integer> entry:hm.entrySet())
		{
			if(entry.getValue()>1)
			{
				System.out.println(entry.getKey()+":"+entry.getValue());
			}
		} */
		
		char []arr=str.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int count = 1;  // every char occurs at least once

            if (arr[i] == '0') {
                continue; // skip if already marked
            }

            for (int j = i +1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    arr[j] = '0'; // mark duplicate as visited
                }
            }

            if (count > 1) {
                System.out.println(arr[i] + " → " + count);
            }
        }
	}

}
