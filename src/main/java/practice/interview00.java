package practice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class interview00 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    
		
	      String str="younisaaa";
	        
	        char [] arr=str.toCharArray();
	        
	        String result="";
	        
	       HashSet<Character> hs= new HashSet<>();
	       
	       for(int i=0;i<arr.length;i++)
	       {
	           if(hs.add(arr[i])==true)
	           {
	        	   result +=arr[i];
	           }
	       }
	       
	      
	        System.out.println(result);
	    }
	}


