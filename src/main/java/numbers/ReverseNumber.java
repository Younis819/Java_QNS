package numbers;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int num=12345;
       int revNum=0;
       while(num!=0)
       {
    	  int digit= num%10;
    	  revNum=revNum*10+digit;
    	  num=num/10;
       }
       System.out.println(revNum);
	}

}
