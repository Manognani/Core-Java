package OOPSs;

public class Savingsaccount extends Account implements ATMservice,Onlineservice {
	
	public void accounttype() {
		System.out.println("savings account");
		
	}
	
	
	@Override
	public void fundtransfer() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		
	}
	public static void main(String[] args) {
		Savingsaccount sa=new Savingsaccount();
		sa.accounttype();
		sa.dispute();
	}

}
// Hybrid inheritance=single inheritance+ multi inheritance