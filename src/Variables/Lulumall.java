package Variables;

public class Lulumall {
	
	public int mobiles() {
	int realme=12000;
	int Iphone=14000;
	int total=realme+Iphone;
	return total;
	
}
public int appliances() {
	int fridge=15000;
	int AC= 20000;
	int total=fridge+AC;
	return total;
}
public int vegtables() {
	int tomota=10;
	int mirchi=50;
	int total=tomota+mirchi;
	return total;
}
	
public int cloths() {
	int shirt=500;
	int saree=5000;
	int Dress=2500;
	int total=shirt+saree+Dress;
	return total;
}

public static void main(String[] args) {
	Lulumall m1=new Lulumall();
	int totalMobileBill=m1.mobiles();
	System.out.println("mobile bill::"+totalMobileBill);
	int totalApplianceBill=m1.appliances();
	System.out.println("Appliaence bill::"+totalApplianceBill);
	int totalvegtablesBill=m1.vegtables();
	System.out.println("Vegtables bill::"+totalvegtablesBill);
	int totalclothsBill=m1.cloths();
	System.out.println("Cloths bill::"+totalclothsBill);
	int totalbill=totalMobileBill+totalApplianceBill+totalvegtablesBill+totalclothsBill;
	System.out.println("Total Bill::"+totalbill);
	
}

}
