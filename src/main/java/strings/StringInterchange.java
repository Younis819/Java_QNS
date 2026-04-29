package strings;

public class StringInterchange {

	public static void main(String[] args) {
		
		
		String str = "hi bye";
		String [] arr=str.split(" ");
		String rev="";
		for(int i=arr.length-1;i>=0;i--) {
			
			rev=rev+arr[i]+" ";
		}
		
		System.out.println(rev);
	}

}
