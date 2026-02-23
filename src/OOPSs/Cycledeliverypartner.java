package OOPSs;

public class Cycledeliverypartner extends Deliverypartner{
	public void Echofriendlyorder() {
		System.out.println("Echo friendly order delivery by cycle");
	}
	public void Deliverorder() {
		System.out.println("Delivery order by cycle partner");
	}
	public static void main(String[] args) {
		Cycledeliverypartner cdp=new Cycledeliverypartner();
		cdp.Acceptorder();
		cdp.Pickuporeder();
		cdp.Echofriendlyorder();
		cdp.Deliverorder();
	}

}
