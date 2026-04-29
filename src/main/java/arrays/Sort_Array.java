package arrays;

import java.util.Arrays;

public class Sort_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] numbers= {10,30,40,60,20};
		for(int i=0;i<numbers.length;i++)
		{
			for(int j=0;j<numbers.length-1;j++)
			{
				if(numbers[j]>numbers[j+1])
				{
					int temp=numbers[j];
					numbers[j]=numbers[j+1];
					numbers[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(numbers));

	}

}
