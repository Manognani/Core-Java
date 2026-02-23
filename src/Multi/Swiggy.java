package Multi;

public class Swiggy extends Thread {  // 1.extends with threads 
	
	// lock mechanism
	@Override
	
	public synchronized void run() {  // add synchronized key word
		for(int i=0;i<10;i++) {
			System.out.println("Thread Id "+Thread.currentThread().getId());
		}
	}
	public static void main(String[] args) {
		Swiggy s=new Swiggy();  // object level lock --s 
		Thread t1=new Thread(s);
		t1.start();
		Thread t2=new Thread(s);
		t2.start();
		Thread t3=new Thread(s);
		t3.start();
	}
	
	

}
// In synchronized thread work with lock mechanism. at a time one thread execution happen. 
// there is no parallel execution. but which thread 1st  perform the execution we don't know. 
// if thread1 have the lock completely execute the program then thread2 take that lock to perform the execution.
// in Asynchonization thread its parallel execution as per thread avalilability.which thread perform execution we don't know.