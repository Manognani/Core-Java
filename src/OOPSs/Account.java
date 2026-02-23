package OOPSs;

public class Account {     // implements ATMservice,Onlineservice { // using extends keyword using only one super class. 

	/*
	 * @Override public void fundtransfer() { // TODO Auto-generated method stub
	 * System.out.println("Funds are transfering from the account");
	 * 
	 * }
	 * 
	 * @Override public void withdraw() { // TODO Auto-generated method stub
	 * System.out.println("withdraw amount from account"); } public static void
	 * main(String[] args) { Account a=new Account(); a.fundtransfer();
	 * a.withdraw(); }
	 */

// Interface achieve multi inheritance.one child multiple parents




	 public void dispute() {
		 System.out.println("Dispute amount from account");
	 }
	 public static void main(String[] args) {
		 Account a=new Account();
		 a.dispute();
	 
	 }
	 }

