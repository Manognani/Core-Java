package Multi;

public class Uber extends Thread { // extends with threads 
	
	public void run() {
		data();  
	}

    private static  synchronized void data() { //  ub lock      // add static to the class level for execution consistency.
    	for(int i=0;i<10;i++) {
    		System.out.println("thread Id ::"+Thread.currentThread().getId());
    	}
    	
    }
public static void main(String[] args) {
	Uber u1=new Uber();     // u1 lock 
	Thread t1=new Thread(u1);     // t1 
	t1.start();
	Thread t2=new Thread(u1);     // t2    
	t2.start();
	Uber u2=new Uber();        // u2 lock 
	Thread t3=new Thread(u2);   // t3
	t3.start();     
	Thread t4= new Thread();     // t4
	t4.start();
			
}
}
// create 2 objects for one class, 2 locks are there so threads executions was parallel.so no data consistency and safety.
// I synchronize lock at class leave by using static keyword.threads are executed one after another. which one perform 1st we don't know.
// in this synchronized multi threading have consistency and data safety.
// one thread executing remain wait then others threads perform the executio9n.
// at a time multiple tasks perform 