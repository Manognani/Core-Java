package Feautures8;

import java.util.function.Supplier;

public class Suppliertest {
	public static void main(String[] args) {
		Supplier<Integer> s1=new Supplier<Integer>() {
			
			@Override
			public Integer get() {
				return 5*5;
			}
		};
	System.out.println(s1.get());
		
System.out.println("=====================");
		
	
	Supplier<Integer> s2=()->  7*5;
		
	System.out.println(s2.get());

}
}
//consumers functionalinterface.
//it take input and it is not returing anything
//using accept() methods.
//Supplier functionalinterface.
// it dont have any input/parameters but it returns some value.
//using get() methods.
//predicate functionalinterface
//it return somthing and it take input also means parameters.
//this interface have test() method.
//it always return boolean value.
//function is functionalinterface.
//take input and return some value.
//ovverride apply() method.
//function have data type and return value.