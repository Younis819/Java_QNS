package hashmapDemo;

import java.util.HashMap;

public class ContainsValue {

	public static void main(String[] args) {
		HashMap <String, String>hm=new HashMap<>();
		hm.put("name", "Ragnor");
		hm.put("age", "40");
		hm.put("occupation", "Actor");
		boolean status;
		if(!hm.containsKey("name")) {
		    status=true;
			System.out.println(status);
		}
		else {
			status=false;
			System.out.println(status);
		}
		
	}

}
