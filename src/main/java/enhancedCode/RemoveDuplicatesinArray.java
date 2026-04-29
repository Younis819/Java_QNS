package enhancedCode;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {1,4, 5, 4, 6, 7, 5, 6,4};
        int n = arr.length;
        
        for(int i=0;i<n;i++)
        {
        	boolean isDuplicate =false;
        	for(int j=i+1;j<n;j++)
        	{
        		if(arr[i]==arr[j])
        		{
        			isDuplicate =true;break;
        		}
        	}
        	
        	if(isDuplicate ==false)
        	{
        		System.out.println(arr[i]);
        	}
        }
        
        
		
		//use LinkedHashSet to maintain the insertion order
		/*int arr[] = {1,4, 5, 4, 6, 7, 5, 6};
		
		Set<Integer> hs=new LinkedHashSet<>();
		
		for(int n:arr)
		{
			hs.add(n);
		}
		
		System.out.println(hs); */
		
	/*	int arr[] = {1,4, 5, 4, 6, 7, 5, 6,4};
		
		Set<Integer> hs=new HashSet<>();
		
		
	      for(int i=0;i<arr.length;i++
	    		  ) {
	    	  if(hs.add(arr[i])==false)
	    	  {
	    		  System.out.println(arr[i]);
	    	  }
	      } */
	}

}
