package strings;

public class RegularExpressionsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Extract the word form the string
				String str="we love java";
				String res=str.replaceAll("\\bwe\\b", "").trim();
				System.out.println(res);//love java
				
				String name="younis";
				String namewitoutvowels=name.replaceAll("[aeiouAEIOU]", "");
				System.out.println(namewitoutvowels); //yns
				System.out.println(name.replaceAll("[^aeiouAEIOU]", "")); //oui
				
				String text="abc123";
				System.out.println(text.replaceAll("\\D", ""));//123
				System.out.println(text.replaceAll("\\d", ""));//abc
				
				String txt="welcome to java";
				System.out.println(txt.replaceAll("\\s", "*")); //welcome*to*java

	}

}
