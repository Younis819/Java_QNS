package numbers;

public class OddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=102345;
		while(num!=0)
		{
			int digit=num%10;
			if(digit%2==0)
			{
				System.out.println(digit+" :Even");
			}
			else
			{
				System.out.println(digit+" :ODD");
			}
			num=num/10;
		}

	}

}
