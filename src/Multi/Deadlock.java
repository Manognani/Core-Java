package Multi;

public class Deadlock {
	public static void main(String[] args) {
		String lock1="Sai";
		String lock2="Raju";
		Thread t1=new Thread(new Runnable() {
			
			@Override
			public void run() {
				synchronized (lock1) {
					System.out.println("t1 thread required "+lock1);
					synchronized (lock2) {
						System.out.println("t1 thread required "+lock2);
						
					}
				}
				
			}
		});
		t1.start();
Thread t2=new Thread(new Runnable() {
			
			@Override
			public void run() {
				synchronized (lock2) {
					System.out.println("t2 thread required "+lock2);
					synchronized (lock1) {
						System.out.println("t2 thread required "+lock1);
						
					}
				}
				
			}
		});
		t2.start();
	}

}
// t1 and t2 waiting for each other locks is called dead lock. here assign locks to threads manually.
//to remove the thread from waiting state--notify();
//to remove thre mutiple threads from waiting state-- notifyall();
// volatile keyword,volatile variable will read the data from main memory always.
//its doesn't fetch any catch data
//this variable use this for flag values.
//executor is a frame work.
//using executors we no need to create thread manually
//

