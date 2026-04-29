package arrays;

public class ArrayPrac_3 {

	public static void main(String[] args) {
		String [] countries= {"India","Maldivess","SriLanka"};
		String maxAlpha=countries[0];
		for(int i=1;i<countries.length;i++)
		{
			if(countries[i].length()>maxAlpha.length())
			{
				maxAlpha=countries[i];
			}
		}
		System.out.println(maxAlpha);

	}

}
