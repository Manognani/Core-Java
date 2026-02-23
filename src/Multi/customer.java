package Multi;

public class customer {
	int bankbal=2000;
	
	public synchronized void withdraw(int withdrawamount) throws InterruptedException {   // bharath withdraw 5000 amount
		System.out.println("customer came to withdraw amount...");
		if(bankbal<withdrawamount) {
			System.out.println("sorry sir,we don't have enough amount,please wait");
			wait();
		}
		System.out.println("customer withdraw amount successfully....");
		bankbal=bankbal-withdrawamount;
	}
	public synchronized void deposite(int depositeamount) {
		System.out.println("customer came to deposite the amount..");
		bankbal=bankbal+depositeamount;
		System.out.println("customer deposite successfully");
		System.out.println("notifying.....");
		notify();
	}

}

// wait belogns to object class, wait the thread 
// notity relaese the lock for one wait.
//notify all release the lock for all waits.