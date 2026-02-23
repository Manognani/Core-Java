package Streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class NumberStreamTest {
	public static void main(String[] args) {
		// conver list into arrays using "aslist"
		List<Integer> list=Arrays.asList(12,10,15,4,7,9,5,3,25,17,13,11,85,96);  
		              list.stream()
		              .filter(x->x%2==0)                                               // apply conditon| filter have predicate retun some value so process the next step. 
		              .map(x->x*2)                                                    // to apply logic| map have function return some value so process the next step.
		              .sorted()                                                       // sorted the data,sort method return stream so process next step
		              .distinct()                                                     // remove duplicate, this method return stream
		              .limit(4)                                                        // limit the results
		              .skip(2)                                                         // skip the data. 
		              .forEach(x->System.out.println(x));                              // to ietarate the objects/elements.
		              
		              System.out.println("================================");
		              
		              list.stream().forEach(x->System.out.println(x));                 // doing all these operation again ietare the list get all data.
		                                                                                 // using straem cant modify the data it just process the data.
		              System.out.println("=============Collect===============");
		              List<Integer>oddList=list.stream().filter(x->x%2!=0).collect(Collectors.toList());  // after stream the data,this data u want to use agai and again store in other variable and using collect(collectors.tolist());
		              System.out.println(oddList);
		              
		              System.out.println("===============min===============");                   // .mapToInt() //stream<Integer> means process the integer, not process directly so convert into intstream then find process given int value.
		              int min=list.stream().mapToInt(x->x).min().getAsInt();                    //.getAsInt()- When you do operations like max(), min(), or findFirst() on an IntStream, Java doesn’t return an int directly.
		              System.out.println(min);
		              
		              System.out.println("=============max===================");
		              int max=list.stream().mapToInt(x->x).max().getAsInt();
		              System.out.println(max);
		              
					  System.out.println("===========count==============");
					  long count=list.stream().count();
					   System.out.println("count ::"+count);
						
						System.out.println("=====================sum===========");
					   long sum=list.stream().mapToInt(x->x).sum();
						System.out.println(sum);
						
						System.out.println("===========match operations");
						
						boolean anyMatch=list.stream().anyMatch(x->x==2);
						System.out.println(anyMatch);
						
						boolean allMatch=list.stream().allMatch(x->x<100);
						System.out.println(allMatch);
						
						boolean noneMatch=list.stream().noneMatch(x->x==2);
						System.out.println(noneMatch);
						
						System.out.println("=============find operations==========");
						
						Optional<Integer> findAny=list.stream().findAny();
						System.out.println(findAny.get());
						
						Optional<Integer> findfirst=list.stream().findFirst();
						System.out.println(findfirst.get());
					}
	}


// employee class-- 100 employee
               //   -- want java department
                //     --  add 10% salary hike
                 //       -- then sort the data
//using Stream APIs to processes the data step by step it is pipiline, cant modify the data.
// using lamda expresions to add unique functinality 
// 1.intermeditae 