package OOPSs;

public class Accountholder {
	private String holdername;
	private int Accountnumber;
	public int balance;
	private String Ifsc; // right click -source-generate setters and getters.get below code.s
	public String getHoldername() {
		return holdername;
	}
	public void setHoldername(String holdername) { // setter means initialize the data
		this.holdername = holdername;
	}
	public int getAccountnumber() { // getter means read the data
		return Accountnumber;
	}
	public void setAccountnumber(int accountnumber) {
		Accountnumber = accountnumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		if(balance<0) {
			throw new IllegalStateException("Balence cannot be negative");
		}
		this.balance = balance;
	}
	public String getIfsc() {
		return Ifsc;
	}
	public void setIfsc(String ifsc) {
		Ifsc = ifsc;
	}
	
	
	

}
// Encapsulation means protect the data, by creating private properties and public getters & setters methods.