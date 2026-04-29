package arrays;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
		int a[]= {10,20,30,40};
		int rev[]=new int [a.length];
		
		int j=0;
		for(int i=a.length-1;i>=0;i--)
		{
			rev[j++]=a[i];
			
		}
		System.out.println(Arrays.toString(rev));

	}

}
