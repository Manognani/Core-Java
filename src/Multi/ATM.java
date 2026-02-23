package Multi;

public class ATM {
	volatile boolean maintanancemode=false;  // true
	public void transactionprocess() {
		System.out.println("customer came to transaction process...");
		while(!maintanancemode) { // false
			// transaction process is going on...
			 // System.out.println("while loop running....");
		}
		System.out.println("ATM is stopped for maintainance");
	}
public void maintanance() {
	System.out.println("Admin changing maintanance mode...");
	maintanancemode=true;
}
public static void main(String[] args) throws InterruptedException {
	ATM atm=new ATM();
	Thread atmtranscation=new Thread(new Runnable() {

		@Override
		public void run() {
			atm.transactionprocess();
		}
			
			
		});
	atmtranscation.start();
	Thread.sleep(4000);
	atm.maintanance();
}

}
// volatile fetch the data from main memory.not cache memory.