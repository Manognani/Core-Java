package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class MethodreferenceTest {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(12,13,2,6,4,8,10,1,7,5,9);
		
		list.stream()
		.filter(x->x%2==0)
		.map(x->x+2)
		.forEach(System.out::println);
		
		System.out.println("====================using static methods==========");
		
		list.stream()
		.filter(x->Reference.even(x))
		.map(x->Reference.addition(x))
		.forEach(System.out::println);
		
		list.stream()
		.filter(Reference::even)    // using method reference apply to static methods 
		.map(Reference::addition)
		.forEach(System.out::println);
		
		System.out.println("====================using instance methods==========");
		Reference ref=new Reference();
		list.stream()
		.filter(x->ref.odd(x))
		.map(x->ref.multipy(x))
		.forEach(System.out::println);
		
		list.stream()               // using method reference apply to  instance methods          
		.filter(ref::odd)
		.map(ref::multipy)
		.forEach(System.out::println);
		
		System.out.println("===============Arbitory method reference===============");
		
		List<String> list1=Arrays.asList("ramu","somu","suresh","ramesh","somesh");
		
		list1.stream()
		     .filter(x->x.contains("u"))
		     .map(x->x.toUpperCase())
		     .forEach(System.out::println);
		
		list1.stream()
		.filter(x-> x.contains("u"))        // without using reference, class name.method name to apply methodreference in instance methods
		.map(String::toUpperCase)
		.forEach(System.out::println);
		 
	System.out.println("===================new object=================");	
	
	   // Function<Integer, Student> fun= t-> new Student(t);   create new object with method reference.
	    Function<Integer, Student> fun=Student::new;
	    Student stu=fun.apply(101);
	    System.out.println(stu);
	   
			
		
		
		    
	}

}
