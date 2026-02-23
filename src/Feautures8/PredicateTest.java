package Feautures8;

import java.util.function.Predicate;

public class PredicateTest {
	public static void main(String[] args) {
		
		Predicate<Integer> p1=new Predicate<Integer>() {
			
			@Override
			public boolean test(Integer t) {
				
				return 10/2==5;
			}
		};
	          boolean result=p1.test(10);
	          System.out.println(result);
	          System.out.println("===================");
	          Predicate<String> p2= t-> t.length()==5 ;
	  			
	  		
	  	          boolean result1=p2.test("manu");
	  	          System.out.println(result1);
	          
	}
		
	}
	
// predicate functionalinterface
// it return somthing and it take input also means parameters.
// this interface have test() method.
// it always return boolean value.