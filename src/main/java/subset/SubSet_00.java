package subset;

public class SubSet_00 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int arr[] = {1,2,3,4,5,6,7,8};
		
		//System.out.println(Integer.toBinaryString(5));
		
		//2^n=1<<n
		int n=arr.length;
		System.out.println(1<<n);
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.println();
		}
		

	}

}
