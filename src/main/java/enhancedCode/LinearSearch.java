package enhancedCode;

public class LinearSearch {

	public static void main(String[] args) {
		
		int[] arr = {10, 30, 50, 20, 60};
		
		int target=20;
		boolean found=false;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==target)
			{
				System.out.println("Element "+target+" Found at "+i);
				found=true;
				break;
			}
		}
		if(found==false)
		{
			System.out.println("Element " + target + " not found");
		}
		
		
	}

}
