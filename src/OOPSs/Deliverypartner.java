package OOPSs;

public class Deliverypartner {
	
	public void Acceptorder() {
		System.out.println("Accept order from restauret");
	}
	public void Pickuporeder() {
		System.out.println("pickup order from restaurent");
	}
	public void Deliverorder() {
		System.out.println("deliver order by delivery partner");
	}
	public static void main(String[] args) {
		Deliverypartner dp=new Deliverypartner();
		dp.Pickuporeder();
		dp.Acceptorder();
		
	}

}


