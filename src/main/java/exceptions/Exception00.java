package exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Exception00 {
	
	
	static void readFile(String path) throws Throwable
	{
		try {
			FileReader reader=new FileReader(path);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw e;
		}
		System.out.println("File opened successfully");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Exception00.readFile("");
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("cccccccccccccccccccccccccc");
		
	

	}

}
