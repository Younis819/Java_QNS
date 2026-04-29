package arrays;



public class EqualArrays {

	public static void main(String[] args) {
		
		int []a= {1,2,3};
		int []b= {1,2,3};
		boolean status=true;
		if(a.length == b.length)
		{
			for(int i=0;i<a.length;i++)
			{
				if(a[i] != b[i])
				{
					status=false;break;
				}
			}
		}
		else {
			status =false;
		}
     System.out.println(status);
	}

}
