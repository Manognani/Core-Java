package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Terminaloperations {
	public static void main(String[] args) {
		IntStream.range(0, 15).forEach(System.out::println); // print numbers in range of 0 to 15.
		
		System.out.println("===============================");
		
		IntStream.range(5, 20).parallel().forEach(System.out::println);  // using parallel() to data execution is asynchronus means no order in data.
		
	
		IntStream.range(10, 30).parallel().forEachOrdered(System.out::println); // the papallel execution of data we want order using foreachordered
		
		System.out.println("===========to array==========");
		List<Integer> list=Arrays.asList(12,14,5,17,19);
		Object[] arr1=list.toArray();
		System.out.println(arr1);
		Object[] arr2=list.stream().toArray();
		System.out.println(arr2);
		Integer[] arr3=list.stream().toArray(x-> new Integer[x]);
		Integer[] arr4=list.stream().toArray(Integer[]::new);
		
		System.out.println("============reduce============");
		                    //0+12+14+5+                                                                                  
		
		int sum=list.stream().reduce((x,y)->x+y).get();
		System.out.println(sum);
		list.stream().reduce((x,y)->Integer.min(x, y)).get();
		list.stream().reduce(Integer::max).get();
		
	}
	
	
	

}
