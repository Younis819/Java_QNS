package frequentlyasked;

public class Count_Occurances {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcdABCDabcd";
        char arr[]=str.toCharArray();
        System.out.print("{");
        for(int i=0;i<arr.length;i++)
        {
        	if(arr[i]=='0')
            {
            	continue;
            }
            int count=1;
            
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                    arr[j]='0';
                }
            }
           System.out.print(arr[i]+"="+count); 
           if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("}");
	}

}
