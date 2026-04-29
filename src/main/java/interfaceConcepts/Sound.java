package interfaceConcepts;

public class Sound implements Animals{

	public static void main(String[] args) {
		
		Color y=new Color();
		y.black();
		
		Sound x=new Sound();
		x.tiger();
		

	}

	@Override
	public void Dog() {
		// TODO Auto-generated method stub
		System.out.println("Wofff");
		
	}

	@Override
	public void cat() {
		// TODO Auto-generated method stub
		System.out.println("meowww");
		
	}
	
	public void tiger()
	{
		System.out.println("Khrrrrr");
	}

}
