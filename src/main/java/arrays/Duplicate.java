package arrays;

public class Duplicate {

	public static void main(String[] args) {
		        int[] arr = {1, 2, 3, 2, 4, 5, 1};
		       boolean flag=false;
		        for(int i=0;i<arr.length;i++)
		        {
		        	for(int j=i+1;j<arr.length;j++)
		        	{
		        		if(arr[i]==arr[j])
		        		{
		        			System.out.println("Duplicates found: "+arr[i]);
		        			flag=true;
		        		}
		        	}
		        }
		        if(flag=false)
		        {
		        	System.out.println("No duplicates");
		        }
		    }
		

	}


