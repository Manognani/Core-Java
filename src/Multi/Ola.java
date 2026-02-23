package Multi;

public class Ola extends Thread {
	
	
	public void run() {
		synchronized (this) {          // synchronization for this part using synchronization block.
		for(int i=0;i<10;i++) {
			System.out.println("Thread Id ::"+Thread.currentThread().getId()+" i::");
		    }
		
		} 
		
		for(int j=0;j<10;j++) {
			System.out.println("Thread Id ::"+Thread.currentThread().getId()+" j::");
		}
	}
	public static void main(String[] args) {
		Ola o=new Ola();
		Thread t1=new Thread(o);
		t1.start();
		Thread t2=new Thread(o);
		t2.start();
	}

}
//Multiple objects create lock at class level all threads are performed one after another.by using static keyword.
// Multiple objects and multiple threads are there, parallel execution happen but i want 1st loop synchronization and 2nd one Asynchronization.
// so i create synchronization block for 1st loop.. so here one thread execution happen 2nd one parallel execution happen. 