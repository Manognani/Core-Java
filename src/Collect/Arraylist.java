package Collect;

public class Arraylist {
	public static void main(String[] args) {
		int arr[]=new int[4];  // create object for array
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		// arr[4]=50;                // what are the limit we give that only perform in arrays this is limitation of array, to over come this to use arrya list.
		for(int i=0;i<arr.length;i++) {          // for loop
			System.out.println(arr[i]);
		}
		System.out.println("================");
		
	
	for(int val:arr) {                      // using "for each" insted of using for loop. no need give the arrays manually.
		System.out.println(val);
	}

}
}
