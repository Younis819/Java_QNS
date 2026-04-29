package arrays;

import java.util.Arrays;

public class ArrayPrac_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//The Arrays.copyOf() method is used to create a new array by copying elements from an existing array
				//Copying an Array with Same Size
				//Arrays.copyOf(originalArray, newLength)
				
				int[] original = {1, 2, 3, 4, 5};
				int []copy=Arrays.copyOf(original,original.length);
				System.out.println(Arrays.toString(copy));
				
				//Expanding an Array When New Data Comes In
				String[] students = {"Alice", "Bob", "Charlie"};
				students=Arrays.copyOf(students, students.length+1);
				students[3]="Michael";
				System.out.println(Arrays.toString(students));
				
				//reduce the array size by removing the last employee
				String[] employee={"John", "Emma", "Michael", "Sophia"};
				employee=Arrays.copyOf(employee, employee.length-1);
				System.out.println(Arrays.toString(employee));
				
				//Checks if two arays are equal
				String[] arr1 = {"Alice", "Bob", "Charlie"};
				String[] arr2={"John", "Emma", "Michael"};
				boolean status=Arrays.equals(arr1, arr2);
				System.out.println(status); //false 
				
				//The Arrays.fill() method is used to fill an entire array or a portion of it with a specific value.
			//	Arrays.fill(array, value);             // Fills entire array with 'value'
			//	Arrays.fill(array, fromIndex, toIndex, value); // Fills a range with 'value'
				int[] arr = new int[5];
				Arrays.fill(arr, 7);
				System.out.println(Arrays.toString(arr));
				
				int []arr3= {1,2,3,6};
				Arrays.fill(arr3, 1,3,0);
				System.out.println(Arrays.toString(arr3));
		       
				int [] digits= {20,30,10,40};
				Arrays.sort(digits);
				System.out.println(Arrays.toString(digits));
				
	}

}
