package Multi;

public class CustomerImpl {
	public static void main(String[] args) {
		customer c1=new customer();
		// withdraw thread
		Thread t1=new Thread(new Runnable() {  // anonymous Interface.
			public void run() {
				try {
					c1.withdraw(22000);
				} catch (InterruptedException e) {
				
					e.printStackTrace();
				}
			}
		});
		t1.start();
		// deposite thread
		Thread t2=new Thread(new Runnable() {
			
			@Override
			public void run() {
				c1.deposite(30000);
				
			}
		});
		t2.start();
	}

}
