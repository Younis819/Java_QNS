package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class ArrayPrac_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<String> testCases=new ArrayList<String>(Arrays.asList("Login","Logout","Search"));
		
        for(String testCase:testCases) {
        	System.out.println("Running testcase: "+testCase);
        }
        
        HashMap<Integer, String> hm=new HashMap<Integer, String>();
        hm.put(101, "Niranjan");
        hm.put(102, "Priyanshu");
        hm.put(103, "Deepak");
        for(int i:hm.keySet()) {
        	System.out.println(i+":"+hm.get(i));
        }
        
        ArrayList<String> arr=new ArrayList<String>();
        arr.add("Mango");
        arr.add("apple");
        arr.add("orange");
        
        System.out.println(arr.get(0));
        
	}

}
