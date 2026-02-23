package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StringStreamTest {
public static void main(String[] args) {
	List<String> list=Arrays.asList("Raju","sanju","santhi","sravanthi","sahithi","isha","nandu","kasmika");
	             list.stream()
	             .filter(x -> x.length() == 7)                                // length 7 of string.
	             .map(x -> x.length()  !=4)                                   // not equal to 4 of filter data
	             .sorted()
	             .distinct()
	             .limit(2)                                                   // limit and skip.
	             .skip(1)
	             
	          .forEach(x->System.out.println(x));
	             
	          System.out.println("========================");
	          
	           list.stream().forEach(x->System.out.println(x));
	           
	       System.out.println("================collect===============");  
	       
	     List<String> list1 =list.stream().filter(x -> x.length() !=4).collect(Collectors.toList());
	           System.out.println(list1);
	           
	       System.out.println("=============Min===================");
	       
	       String minString = list.stream().min(Comparator.comparingInt(String::length)).get();

               System.out.println(minString);
	          
	          System.out.println("=================Max====================");
	          String maxString = list.stream().max(Comparator.comparingInt(String::length)).get();

              System.out.println(maxString);
	          
	          
	          System.out.println("============count============");
	          
	          long count=list.stream().count();
			   System.out.println("count ::"+count);
			   
			 System.out.println("==========sum========="); 
			 
			 int sum=list.stream().mapToInt(String::length).sum();
				System.out.println(sum);
			 
			 System.out.println("===========match operations");
			 
			 boolean anyMatch=list.stream().anyMatch(x->x.length()==4);
				System.out.println(anyMatch);
				
			boolean allMatch=list.stream().allMatch(x->x.length()<100);
				System.out.println(allMatch);
				
			boolean noneMatch=list.stream().noneMatch(x->x.length()==2);
				System.out.println(noneMatch);
				
		System.out.println("=============find operations==========");
				
				Optional<String> findAny=list.stream().findAny();
				System.out.println(findAny.get());
				
				Optional<String> findfirst=list.stream().findFirst();
				System.out.println(findfirst.get());
}
}









