package Feautures8;

import java.util.function.Consumer;

public class ConsumerTest {
	public static void main(String[] args) {
		Consumer<String> con=new Consumer<String>() {
			
			@Override
			public void accept(String t) {
				
				
			}
		};
	     String name=con.accept("Barath");
	    System.out.println(name));
	    
	
		
		System.out.println("===========================");
		
	
	Consumer<String> con1=t-> System.out.println(t);
			
		
	
	con1.accept("Manjith");

}
}

// consumer is functionalinterface have one void method no return value. interface cant create object so create anonmus inner type to ovverride accept().
// void method no return type.it will take input means parameters have.


