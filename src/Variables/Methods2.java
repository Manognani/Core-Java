package Variables;

public class Methods2 {
	public int mobilrprice() {
		//System.out.println("Mobile method called"); // just write this no use for this program
		return 123;
	}
public double amount () {
	//System.out.println("Mobile method called"); // just write this 
	return 20.15;
}
public float miles () {
	//System.out.println("Mobile method called"); // just write this 
	return 3.5f;
}
public String productname () {
	//System.out.println("Mobile method called"); // just write this 
	return "Iphone";
}
public void something () {
	return;
}
public static void main(String[] args) {
	Methods2 m2=new Methods2();
	int mobileprice=m2.mobilrprice();
	System.out.println("mobileprice::"+mobileprice);
	double amount=m2.amount();
	System.out.println("Amount::"+amount);
	float miles=m2.miles();
	System.out.println("Miles::"+miles);
	String productname=m2.productname();
	System.out.println("String::"+productname);
	
	
	
}
}
