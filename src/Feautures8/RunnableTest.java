package Feautures8;

public class RunnableTest {
	
	public static void main(String[] args) {
		String lock="sai";
		Thread t1=new Thread(new Runnable() {
			
			@Override
			public void run() {
	
					System.out.println("Thread required "+lock);
					
				}
		});
		           t1.start();
		           
		      System.out.println("========================");     
		           
		           String lock1="sai";
		    	 t2 = -> System.out.println("Thread required "+lock);
		   					
		   				
		   		
		   		           t1.start();
		           
}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
			
		
