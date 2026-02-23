package OOPSs;

public class Cred extends Billdesk {
	
	public void Loans() {
		System.out.println("Cred Loans Paments");
	}
	public void Cards() {
		System.out.println("Cred cards Payments");
	}
	public void cibil() {
		System.out.println("Cred cibil score");
	}
	public void paments() {
	}
		public void UPIpayment() {
			System.out.println("Cred upi payments");
		}
		public static void main(String[] args) {
			Cred c=new Cred();
			c.Loans();
			c.Cards();
			c.cibil();
			c.UPIpayment();
			c.paymentprocess();
		}
	}


