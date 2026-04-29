package arrays;

import java.util.Arrays;

public class EnterElementsinArray {

	public static void main(String[] args) {
		// Fill elements in the array from 1 to 7

		int [] arr=new int[7];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=i+1;
		}
		System.out.println(Arrays.toString(arr));
		
		//Fill same element in the array 
		int [] num=new int[7];
		Arrays.fill(num, 7);
		System.out.println(Arrays.toString(num));
	}

}
