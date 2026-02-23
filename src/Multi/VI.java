package Multi;

public class VI extends Thread {             //1. Extends with Thread class
	
	public void run() {
		System.out.println(" Run method ....");   //2. Override run method
	}
	
	
public static void main(String[] args) {
	VI v=new VI();                                // 3. create object for custom class(VI)
	// v.run();                                   // 4. directly not call the run method
	
	Thread t1=new Thread(v);                       // 5. create object for thread class.
	  t1.start();                                 // 6. call the run method by using start() method thread class
	  
	  // then thread will start and calls the run method.
	
	}                      
}
// As for our requirement create custom thread to call and start the threads.
// single -------  low performance -syncrnous  and multi thread - high performance -- its Asyncronus.
// we can give access to multiple users at a time by creating multiple threads.