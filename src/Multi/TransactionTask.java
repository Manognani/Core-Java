package Multi;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class TransactionTask implements Runnable {
	
		int TransactionId;

		public TransactionTask (int transactionId) {
			super();
			this.TransactionId = transactionId;
		}
		@Override
		public void run() {
			System.out.println("Transaction Id ::"+TransactionId+" is processing"+" by ::"+Thread.currentThread().getName());
			
		}
		public static void main(String[] args) {
			ExecutorService es=Executors.newFixedThreadPool(5);  //its static mehtod. newthreadpool() method of executors class.
			                es.submit(new TransactionTask(101)); // Transactiontask is a one task
			                es.submit(new TransactionTask(102));
			                es.submit(new TransactionTask(103));
			                es.submit(new TransactionTask(104));
			                es.submit(new TransactionTask(105));
			                
			                es.shutdown();
		}

	}


// using excutorservice to create multiple  threads at a time without careate manualy.
// 
