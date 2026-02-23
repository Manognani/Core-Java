package Methods;

public class Methodcalling1 {
	int total;  //declaration 
	int totalval=123; // Initialization
	public int mobiles() {
		int samsung=10000;
		int realme=14000;
		total=samsung+realme;
		return total;
	}
	public int electronics () {
		int laptop=25000;
		int tv=50000;
		total=laptop+tv;
		return total;
		
	}
	public void totalbill() {
		int mobilebill=mobiles();
		int electronicsbill=electronics();
		int totalbill=mobilebill+electronicsbill;
		System.out.println(totalbill);
	}
public static void main(String[] args) {
	Methodcalling1 mc=new Methodcalling1();
	mc.totalbill();
	
	
}
}
// using customized method to call the main methods. if you have huge main methods that time using this
//customized method to call the other methods.