package exceptions;

import java.io.FileReader;
import java.io.IOException;

public class SpecificExceptions {

	
	// Method declares ONLY specific checked exception
    static void readFile(String path) throws IOException {
        FileReader reader = new FileReader(path); // may throw IOException
        System.out.println("File opened successfully");
        reader.close();
    }

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			readFile("test.txt");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
        // Unchecked exception (no throws needed)

		try {
		int[] arr = new int[3];
        System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
            System.out.println("Invalid array index accessed");

		}
        System.out.println("Program continues normally...");

	}

}
