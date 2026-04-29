package arrays;

public class PossibleSubArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] c = {1, 3, 5, 2, 4, 6};
        int target = 6;
        int minLen = Integer.MAX_VALUE;
        
        for (int i = 0; i < c.length; i++) {
            int sum = 0;
            for (int j = i; j < c.length; j++) {
                sum += c[j];
            }
            System.out.println(sum);
        }
	}

}
