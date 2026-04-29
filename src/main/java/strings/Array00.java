package strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Array00 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int num []= {112,34,53,281,300,25,22,18};
		ArrayList<Integer> al=new ArrayList<Integer>();
		for(int i=0;i<=num.length-1;i++)
		{
			al.add(num[i]);
		}
		Collections.sort(al);
		System.out.println("2nd min:"+al.get(1));
		System.out.println("2nd Max:"+ al.get(al.size()-2));

	}

}
