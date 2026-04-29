package numbers;

public class JavaMathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//The Math.max(x,y) method can be used to find the highest value of x and y:
				int a=10,b=25;
				System.out.println("Max Number: "+ Math.max(a, b));
				System.out.println("Min Number: "+Math.min(a, b));
				
				//The Math.sqrt(x) method returns the square root of x:
				System.out.println(Math.sqrt(b)); //5
				
				//Math.random() returns a random number between 0.0 (inclusive), and 1.0 (exclusive):
				System.out.println(Math.random());
				
				//if you only want a random number between 0 and 100, you can use the following formula:
				int randomnumber= (int)(Math.random()*100);
				System.out.println(randomnumber);
	}

}
