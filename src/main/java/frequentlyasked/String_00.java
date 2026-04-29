package frequentlyasked;

public class String_00 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * == → checks if two references are pointing to the same object in memory.

          equals() → checks if two objects have the same value/content.
		 */
		String str1="jack";
		
		String str2="ja"+"ck"; //"ja" and "ck" are string literals (constants).
		                       //The Java compiler concatenates them at compile time into "jack".
		
		
		
		String str3="ja".concat("ck");//"ja" is a literal in the pool."ck" is also in the pool.
                                      //.concat("ck") is executed at runtime, so it creates a new String 
		                               //object on the heap with value "jack"
		                               //str3 points to that new object (not the pool object of str1).
		
		System.out.println(str1==str2); //true
		System.out.println(str1==str3); //false
		System.out.println(str1.equals(str3)); //true

	}

}
