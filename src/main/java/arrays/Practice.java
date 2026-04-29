package arrays;

import java.util.*;

public class Practice {
	
	
	
	

	public static void main(String[] args) {
		
        int [] arr={10,40,20,60,70,10,10};
        
        HashSet<Integer> hs=new HashSet<Integer>();
        
        for(int i=0;i<arr.length;i++)

        {
        	if(hs.add(arr[i])==false)
        	{
        		System.out.println(arr[i]);
        	}
        }
        	
				
	}
}
