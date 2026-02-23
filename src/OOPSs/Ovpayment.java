package OOPSs;

public class Ovpayment {
	//cash payment
	public void pay(String PaymentType,int amount ) {
		System.out.println("Payment Type ::"+PaymentType+" Amount ::"+amount);
	}
	// Card payment
	public void pay(String PaymentType,long CardNum, int amount ) {
		System.out.println("payment type ::"+PaymentType+" CardNum ::"+CardNum+" Amount ::"+amount);
	}
	//UPI payment
	public void pay(String PaymentType,String UpiId, int amount ) {
		System.out.println("payment type ::"+PaymentType+" UPIid ::"+UpiId);
	}
	public static void main(String[] args) {
		Ovpayment p=new Ovpayment();
		p.pay("Cash",500);
		p.pay("Card", 1254860l, 2000);
		p.pay("UPI", "Manu@ybi",2500);
		
	}
}
