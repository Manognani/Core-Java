package OOPSs;

public class Bykedeliverypartner extends Deliverypartner {
	
	public void Wearhelmet() {
		System.out.println("Bike delivery partner wear helmet");
	}
	public void Deliverorder() {
		System.out.println("deliver order by bike delivery partner");
	}
	public static void main(String[] args) {
		Bykedeliverypartner bdp=new Bykedeliverypartner();
		bdp.Acceptorder();
		bdp.Pickuporeder();
		bdp.Wearhelmet();
		bdp.Deliverorder();
	}

}
