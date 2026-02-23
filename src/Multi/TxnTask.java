package Multi;

public class TxnTask extends Thread {
	int transactionId;

	public TxnTask(int transactionId) {             // creating constructor for intializing transactionId
		super();
		this.transactionId = transactionId;
	}
	@Override
	public void run() {
		System.out.println("Transaction Id ::"+transactionId+" is processing..."+"By ::"+Thread.currentThread().getName());
	}
	public static void main(String[] args) {
		TxnTask tx=new TxnTask(101);  // insted of writing this TxnTask tx=new TxnTask(101) we have write thread(new TxnTask(102));
		Thread t1=new Thread(tx);
		Thread t2=new Thread(new TxnTask(102));  //write object inside thread directly
		Thread t3=new Thread(new TxnTask(103));
		Thread t4=new Thread(new TxnTask(104));
		Thread t5=new Thread(new TxnTask(105));
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
	}
	
	

}
