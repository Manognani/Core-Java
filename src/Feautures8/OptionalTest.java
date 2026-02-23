package Feautures8;

import java.util.Optional;
// using this optional to avoid null checks and null pointer exceptions. cant handle exceptions just avoid null exceptions.

public class OptionalTest {
	public static void main(String[] args) {
		
	//	Optional<String> opt1=Optional.of(null);
	//	System.out.println(opt1);                   // data get from difft ways if data not get sometimes if you do any operation
		                                            //   without data perform operation means no data 'null' that time get exceptions so execution interrupted.
		                                            // to avoid inttertion using optional to avoid exceptions.  
		
		Optional<String> opt2=Optional.ofNullable(null);
		System.out.println(opt2);
		
		String s=null;                                  // 3 ways to avoid null exceptions. of(),ofnullable(),ispresent.then if condition.
		if(s!=null) {
			System.out.println(s.toUpperCase());
		}else {
			System.out.println("data getting null");
		}
		
		if(opt2.isPresent()) {
			
		}else {
			
		}
		
		Object opt3=Optional.ofNullable("java").orElse("data is getting null");
		System.out.println(opt3);
	}

}
