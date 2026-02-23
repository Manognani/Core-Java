package Multi;

public class Zomato extends Thread {                              //1.extends with thread
	
	public void run() {
		//4.execution of run method -- thread running state
		for(int i=0;i<10;i++) {
			System.out.println("Thread ID ::"+Thread.currentThread().getId());
			try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		// After execution it is dead state --- thread dead state.
	}
	public static void main(String[] args) {
		Zomato z=new Zomato();
		Thread t1=new Thread(z);           //2. while create object for thread class its thread born state. -- Born state
		t1.start();                        //3. while start the thread using thread method it is starting a thread --- Runnable
		t1.start();                       // same thread we can't start again bcz it already in dead state unable to start again.
	}                                      // get illegalathreadstateexception error. 

}

// ============ Thread life cycle ===================