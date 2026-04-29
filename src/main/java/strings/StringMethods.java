package strings;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="This is a java programme";
		char ch=str1.charAt(3); //Returns the character at the specified index (position)
		System.out.println(ch);
		
		//concat :Appends a string to the end of another string
		String str2="language";
		String retuenTypeofConcat=str1.concat(" "+str2);
		System.out.println(retuenTypeofConcat);
		
		//contains()	Checks whether a string contains a sequence of characters	boolean(return type)
		System.out.println(str2.contains("a"));
		
		//contentEquals()	Checks whether a string contains the exact same sequence of characters of the specified CharSequence or StringBuffer	boolean
		System.out.println(str1.contentEquals(str2));
		
		//copyValueOf()	Returns a String that represents the characters of the character 
          /*
           * The copyValueOf() method in Java is a static method of the String class that is used to create a new String from a character array (char[]). It has two versions:

           String.copyValueOf(char[] data): Converts the entire character array into a String.
           String.copyValueOf(char[] data, int offset, int count): Converts a specific portion of the character array into a String.
           */
		char [] arr= {'H','E','L','L','O',' ','J','A','V','A'};
		String str3=String.copyValueOf(arr);
		System.out.println(str3);
		String str4=String.copyValueOf(arr, 6, 4);
		System.out.println(str4);
       // equals() Compares two strings. Returns true if the strings are equal, and false if not
		String str5="apple";
		String str6="apple";
		System.out.println(str5.equals(str6));
	  
		//contentEquals()..when comparing string with string Buffer and StringBuilder
		
		String str7="Java";
		StringBuffer sb=new StringBuffer("Java");
		StringBuilder sbulder=new StringBuilder("Java");
		System.out.println(str7.contentEquals(sb));
		
		//Returns the position of the first found occurrence of specified characters in a string (ReturnType int)
		String string="java";
		System.out.println(string.indexOf('a')); //1
		
		//Returns the position of the last found occurrence of specified characters in a string (ReturnType int)
		System.out.println(string.lastIndexOf('a')); //3
		
		//The substring() method in Java is used to extract a part of a string based on a given starting index and an optional ending index.
		String str8="Hello Java";
		System.out.println(str8.substring(5));
		System.out.println(str8.substring(6,7));
		
		//compareTo Compares two strings lexicographically Return Type(int)
		String fruit="Apple";
		String dryFruit="Apple";
		String veg="Potato";
		System.out.println(fruit.compareTo(dryFruit));
		System.out.println(fruit.compareTo(veg));
		
		//replace() replaces characters and substrings
		String sentence="Hello world";
		System.out.println(sentence.replace('o', 'x')); //Hellx wxrld
		System.out.println(sentence.replace("world", "java")); //Hello java
		
		//replaceAll() replaces only substrings
		String st="Hello123Java";
		System.out.println(st.replaceAll("\\d", "*")); //Hello***Java
		
		//Removing Spaces in a String
		String spaces="Java is fun";
		System.out.println(spaces.replace(" ", "")); //Javaisfun
		
		//Changing File Extensions
		String fileName="Document.txt";
		System.out.println(fileName.replace(".txt", ".pdf")); //Document.pdf
		
		//Replace Vowels With *
		String vowelsSen="Java is fun";	
		String res=vowelsSen.replaceAll("[aeiouAeiou]", "*");
		System.out.println(res);
		
		//The valueOf() method in Java is used to convert different data types (int, double, char, boolean, etc.) into a String.

				int num = 100;
				char letter = 'A';
				char[] chars = {'H', 'e', 'l', 'l', 'o'};
				System.out.println(String.valueOf(num));
				System.out.println(String.valueOf(letter));
				System.out.println(String.valueOf(chars));
				
				//The copyValueOf() method in Java is used to convert a character array (char[]) into a String.
				char[] chars1 = {'H', 'e', 'l', 'l', 'o'};
				System.out.println(String.copyValueOf(chars1));
				//Convert a Portion of Character Array
				System.out.println(String.copyValueOf(chars1, 2,1));
				
				//toCharArray() Converts this string to a new character array  char[]--RT
				
				String fruits="Mango";
				char [] arr11=fruits.toCharArray();
				System.out.println(arr11);
				
				
		
	}

}
