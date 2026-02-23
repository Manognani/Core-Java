package Methods;

public class MethodCalling3 {

	public int mobiles() {
		int realme=2000;
		int samsung=3000;
		int total=realme+samsung;
int gstAmount=gst("mobiles", total);
int totalWithGst=total+gstAmount;
		return totalWithGst;
	}
	
	public int cloths() {
		int shirt=500;
		int tshirt=500;
		int total=shirt+tshirt;
		int gstamount=gst("cloths",total);
		int 
		return total;
		
	}
	
	public int gst(String catg,int bill) {
		
		if(catg.equals("mobiles")) {
			int gstamount=(bill*10)/100;
			return gstamount;
		}else if(catg.equals("cloths")) {
			int gstamount=(bill*20)/100;
			return gstamount;
		}else {
			int gstamount=(bill*18)/100;
			return gstamount;	
		}
	}
	
	public void totalBill() {
		int mobileBill=mobiles();
		int clothsBill=cloths();
		int totalBill=mobileBill+clothsBill;
		System.out.println("total bill:: "+totalBill);
	}
	
	
	
	public static void main(String[] args) {
		MethodCalling3 mc3=new MethodCalling3();
		mc3.totalBill();
	}
}
