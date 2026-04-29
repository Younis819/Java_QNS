package patterns;

public class TwoDArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[][] resolutions = {
	            {1920, 1080}, 
	            {1366, 768},  
	            {768, 1024},  
	            {375, 667}    
	        };
		/*
		 * Ist approach
		 */
		for(int [] row:resolutions)
		{
			for(int val:row)
			{
				System.out.println(val);
			}
		}
		
		/*
		 * 2nd Approach
		 */
		System.out.println("*****************************************");
		
		for(int row=0;row<resolutions.length;row++)
		{
			for(int col=0;col<resolutions[row].length;col++)
			{
				System.out.println(resolutions[row][col]);
			}
		}

	}

}
