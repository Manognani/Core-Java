package Multi;

public class jiomulti extends Thread {     // 1.Extends with thread class or implements runnable to multiple inheritance
	
	public void run() {
		for(int i=0;i<10;i++) {               //2.Override run method from thread class  
			System.out.println("Thread Id- "+Thread.currentThread().getId());
		}
	}
	public static void main(String[] args) {
		jiomulti j=new jiomulti();
		Thread t1=new Thread(j);               //3. create object for threads class  and call the custom reference variable in thread.
		t1.start();                           // 4. using start() method to start the thread and call the run method.
		
		Thread t2=new Thread(j);
		t2.start();
		
		Thread t3=new Thread(j);
		t3.start();
	}

}
 // Multiple threads are using to give access to multiple users. so improve the application performance and productivity.
// out put get as per using multi thread as per availability.
// 