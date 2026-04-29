package arrays;

import java.util.Arrays;

public class ShiftZeros {

	public static void main(String[] args) {
		
		int []a={1, 0, 2, 0, 3};
	       int j=0;
	       for(int i=0;i<a.length;i++)
	       {
	           if(a[i]!=0)
	           {
	               a[j]=a[i];
	               j++;
	           }
	       }
	       while(j<a.length)
	       {
	           a[j]=0;
	           j++;
	       }
	       System.out.println(Arrays.toString(a));
	}

}
