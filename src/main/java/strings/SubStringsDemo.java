package strings;

public class SubStringsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Extracting Domain Name from an Email Address
				String email="younis.bhatt@hotelogix.com";
				int atIndex=email.indexOf("@");
				String domainName=email.substring(atIndex+1);
				System.out.println(domainName);
				
				//Extracting Domain Name from website
				String website="www.google.com";
				int atPosition=website.indexOf(".");
				String dName=website.substring(atPosition+1);
				System.out.println(dName);
				
				//Extracting com website
				String website1="www.google.com";
				int atPlace=website1.lastIndexOf(".");
				String name=website.substring(atPlace+1);
				System.out.println(name);
				
				//Capitalize the first word
		        String fruit="apple";
		        String cap=fruit.substring(0,1).toUpperCase()+ fruit.substring(1);
		        System.out.println(cap);
		        
		        //Getting First Letter of Each Word (Title Case)
		        String sentence ="java is awesome";
		        String [] words=sentence.split(" ");
		        StringBuffer sb=new StringBuffer();
		        for(String word:words) {
		        	String capitalised=word.substring(0,1).toUpperCase()+word.substring(1);
		        	sb.append(capitalised).append(" ");
		        }
		        System.out.println(sb);
	}

}
