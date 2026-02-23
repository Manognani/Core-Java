package Multi;

public class Airtel extends Thread { // extend thread class
	
	public void run() {
		
		System.out.println("Run method...");
		Thread.sleep(400);
	}
	public static void main(String[] args) {
		Airtel a=new Airtel();                         // create object of our run class
		//  a.run();        
		Thread t=new Thread(a);                        // we have to create object for thread class
		t.start();                                     // to start the thread we are using start method from thread class
	}
                                                       // then thread will start and calls the run();
}
