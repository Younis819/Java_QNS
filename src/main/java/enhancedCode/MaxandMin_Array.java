package enhancedCode;

public class MaxandMin_Array {

	public static void main(String[] args) {
		
		int arr[]= {10,2,4,5,1};
		int max=arr[0];
		int min=arr[0];
		for(int num:arr)
		{
			if(num>max) max=num;
			if(num<min) min=num;
		}
		System.out.println(max);
        System.out.println(min);
	}

}
