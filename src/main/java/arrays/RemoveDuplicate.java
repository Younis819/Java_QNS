package arrays;

import java.util.HashSet;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {10,20,30,10};
		HashSet<Integer> hs=new HashSet<Integer>();
		for(int i:arr)
		{
			if(hs.add(i)==false)
			{
				System.out.println(i);
			}
		}
		

	}

}
