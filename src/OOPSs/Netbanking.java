package OOPSs;

public class Netbanking extends Cred {

	public void Loans() {
		System.out.println("HDFC Loans Paments");
	}
	public void Cards() {
		System.out.println("HDFC cards Payments");
	}
	public void cheque() {
		System.out.println("HDFC cheque status");
	}
		public void UPIpayment() {
			System.out.println("HDFC upi payments");
		}
		public static void main(String[] args) {
			Netbanking c=new Netbanking();
			c.Loans();
			c.Cards();
			c.cibil();
			c.cheque();
			c.UPIpayment();
			c.paymentprocess();
		}

}
