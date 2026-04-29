package enhancedCode;

public class SecondMaxMin {

	public static void main(String[] args) {

		int arr[] = { 1, 5, 7, 6, 2, 3, 10 };
		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		int secondMin=Integer.MIN_VALUE;

		for (int i=0;i<arr.length;i++) {
			
			if(arr[i]>max)
			{
				secondMax=max;
				max=arr[i];
			}
			else if(arr[i]>secondMax && arr[i] != max)
			{
				secondMax=arr[i];
			}
			if(arr[i]<min)
			{
				secondMin=min;
				min=arr[i];
			}
			else if(arr[i]<secondMin && arr[i] != min)
			{
				secondMin=arr[i];
			}
			
		}

		
		System.out.println(secondMax);
		System.out.println(secondMin);

	}

}
