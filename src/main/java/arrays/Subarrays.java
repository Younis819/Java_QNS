package arrays;

public class Subarrays {

	public static void main(String[] args) {
		// TODO Auto-generated method 
     
		int num[]= {2,3,4,5,6};
		
		// Outer loop = starting index
       for(int i=0;i<num.length;i++)
       {
    	// Inner loop = ending index
    	   for(int j=i;j<num.length;j++)
    	   {
    		// Print subarray arr[i...j]
    		   System.out.print("[ ");
    		   for(int k=i;k<=j;k++)
    		   {
    			   
    			   System.out.print(num[k]+" ");
    		   }
    		   System.out.print("] ");
    		   System.out.println();
    	   }
       }
	}

}
