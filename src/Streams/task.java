package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class task {
	
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(10,15,20,2,1,5,8,5,2,1,3,3,20);
		            long   secongnumber= list.stream()
		                .map(x->x)
		                .distinct()
		                .sorted(Comparator.reverseOrder())
		                .skip(1)
		                .findFirst().get();
		                System.out.println(secongnumber);
		                
		                
		                
		     System.out.println("=============================");
		                
		                
		        System.out.println(list);    
		        list.stream()
		        .filter(x->x%2==0)  // write a conditon it expect predicate
		        .map(x->x+2)        // write a logic it expect function.
		        .sorted()
		        .distinct()
		        .sorted(Comparator.reverseOrder())  // comparator is a default FunctionalInterface,this comparator have the default revered method it return reverseorder
		        .limit(2)
		        .skip(1)
		        .forEach(x->System.out.println(x));
		        
		    System.out.println("========================collect======================="); 
		    
		                    List<Integer> oddlist= list.stream()
		                           .filter(x->x%2!=0)
		                           .collect(Collectors.toList());// using collect operation to collect some data from the list then forming the data to another list using tolist()method
		                                                          // tolist method in comparator class.without using collect cnat store data in another list bct list interger type, stored data in stream type so there is no compatability.
		                    System.out.println(oddlist);
		    
		    System.out.println("=======================min=============================");
		    
		     int min=list.stream().mapToInt(x->x).min();
               System.out.println(min);
		    
		                
	}
	

}
















