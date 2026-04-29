package strings;

public class Rev_dup_occ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="LooopHle";
		String revstr="";
		for(int i=str.length()-1;i>=0;i--)
		{
			revstr=revstr+str.charAt(i);
		}
		System.out.println(revstr);
		
		char[] arr=str.toCharArray();
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println(arr[i]);
					count++;
				}
			}
		}
		System.out.println(count);

	}

}
