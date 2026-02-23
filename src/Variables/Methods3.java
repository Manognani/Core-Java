package Variables;

public class Methods3 {
	public int mobileprice() {
		return 5000;
	}
 public int amount () {
	 return 1200;
 }
 public static void main(String[] args) {
	Methods3 m=new Methods3();
	System.out.println(m.mobileprice());
	int salaryamount=m.amount();
	System.out.println(salaryamount);
	int salaryamountwithbonus=salaryamount+5000; // whenever reuse the salaryamount so create separate variable name
	System.out.println(salaryamountwithbonus);
}
}
