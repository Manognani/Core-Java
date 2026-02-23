package Feautures8;

import java.util.concurrent.Callable;

public class CallableTest {
	public static void main(String[] args) throws Exception {
		Callable<Integer> c=new Callable<Integer>() {
			
			@Override
			public Integer call() throws Exception {
				
				return 5*5;
				
			}
			
		};
		System.out.println(c.call());
		System.out.println("======================");
Callable<Integer> c1=() -> 7*5; 
   System.out.println(c1.call());

	
	}

}
