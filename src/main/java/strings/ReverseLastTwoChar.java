package strings;

public class ReverseLastTwoChar {

	public static void main(String[] args) {

     String str = "HelloWorld";
     char arr[]=str.toCharArray();
     int n=arr.length;
     char temp=arr[n-2];
     arr[n-2]=arr[n-1];
     arr[n-1]=temp;
     
     String rev=new String(arr);
     System.out.println(rev);
     

	}

}
