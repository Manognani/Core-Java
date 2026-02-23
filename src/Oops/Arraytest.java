package Oops; 
public class Arraytest { // Array means to store the multiple values of same type. 
	public static void main(String[] args) {
		// int - data type
		// arr - reference variable
		// []  - array operator / symbol
		// new  - keyword
		// [4]  - length of array
		int arr[]=new int[4]; // array object.
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		//arr[4]=50;
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]); // when execute the program we get any error, array length 4 am try to execute 5th time so get error.  
		
	}

}
