package enhancedCode;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int numbers[][]= {{10,20,30},{40,50,60,70}};
		
		for(int row=0;row<numbers.length;row++)
		{
			for(int col=0;col<numbers[row].length;col++)
			{
				System.out.print(numbers[row][col]+" ");
			}
			System.out.println();
		}

	}

}
