package numbers;

public class TypeCastingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Widening Casting (automatically) - converting a smaller type to a larger type size
           byte -> short -> char -> int -> long -> float -> double
		 */
		
		int a=10;
		double b=a;
		System.out.println(a);
		
		/*
		 * Narrowing Casting (manually) - converting a larger type to a smaller size type
           double -> float -> long -> int -> char -> short -> byte
		 */
		float c=99.7f;
		int d=(int) c;
		System.out.println(d);
		
	}

}
