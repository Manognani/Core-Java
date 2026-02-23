package OOPSs;

public class Cardeliverypartner extends Deliverypartner {
	public void longorderdelivery() {
		System.out.println("long order delivery by car delivery partner");
	}
	public void Deliverorder() {
		System.out.println("deliver order by car delivery partner");
	}
	public static void main(String[] args) {
		Cardeliverypartner cdp=new Cardeliverypartner();
		cdp.Acceptorder();
		cdp.Acceptorder();
		cdp.longorderdelivery();
		cdp.Deliverorder();
	}

}
