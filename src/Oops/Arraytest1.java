package Oops;

public class Arraytest1 {
	public static void main(String[] args) { // we can write this way with out create object for array
		
		String [] birlaproducts= {"Idea", "Airtel","Pantloons","VI","Birla soft","Birla white","Ultra tech",};
		
		System.out.println(birlaproducts[0]);
		System.out.println(birlaproducts[1]);
		System.out.println(birlaproducts[2]);
		System.out.println(birlaproducts[3]);
		System.out.println(birlaproducts[4]);
		System.out.println(birlaproducts[5]);
		System.out.println(birlaproducts[6]);
		
		System.out.println("=========================");// using for to iterate the array.
		
		
		// Instead of giving 6 mention birlaproducts.lenght
		for (int i=1; i<birlaproducts.length;i++) {
			System.out.println(birlaproducts[i]);
		}
	}
	
	
	

}

// the use of array is to store huge amount of same type of data.