package Methods;

public class Methodscalling2 {
	int total;
	int totalwithgst;
	int gst;
	public int mobiles() {
		int realme=10000;
		int samsung=10000;
		 total=realme+samsung;
		System.out.println("Total amount of mobiles:: "+total);// total amount 20000
		 gst=gst("mobiles",total);
		System.out.println("GST amount on mobiles:: "+gst);
		 totalwithgst=total+gst;
		System.out.println("total with Gst:: "+totalwithgst);
		return totalwithgst;
	}
	public int electronics() {
		int laptop=10000;
		int tv=12000;
		 total=laptop+tv;
		System.out.println("Total amount of electronics:: "+total);// total amount 22000
		int gst=gst("electronics",total);
		System.out.println("GST amount on electronics:: "+gst);
		 totalwithgst=total+gst;
		System.out.println("total with gst::"+totalwithgst);
		return totalwithgst;
	}
	public int cloths() {
		int dress=500;
		int shirt=800;
	total=dress+shirt;
	System.out.println("Total amount of cloths:: "+total);
	int gst=gst("cloths",total);
	System.out.println("GST amount on cloths::"+gst);
	totalwithgst=total+gst;
	System.out.println("total with gst::"+totalwithgst);
	return totalwithgst;
	}
	int gstamount;
	int sgstamt;
	int cgstamt;
	public int gst(String catg,int bill) {
		if(catg.equals("mobiles")) {
		// gstamount=(bill*10)/100; // P IR/100
			sgstamt=(bill*5)/100;
			cgstamt=(bill*5)/100;
		//	sgstamt=gst(catg,bill);
		//	cgstamt=gst(catg,bill);
			 gstamount=sgstamt+cgstamt;
		} else if (catg.equals("electronics")) {
		 // gstamount=(bill*20)/100;
			sgstamt=(bill*5)/100;
			cgstamt=(bill*5)/100;
		//	sgstamt=gst(catg,bill);
		//	cgstamt=gst(catg,bill);
			gstamount=sgstamt+cgstamt;
		} else if (catg.equals("cloths")){
			// gstamount=(bill*5)/100;
			sgstamt=(bill*5)/100;
			cgstamt=(bill*5)/100;
		//	sgstamt=gst(catg,bill);
		//	cgstamt=gst(catg,bill);
			gstamount=sgstamt+cgstamt;
	 }else {
}
		
		  return gstamount;
		
	}
	public void totalbill() {
		int mobilebill=mobiles();
		int electronicsbill=electronics();
		int clithsbill=cloths();
		int totalbill=mobilebill+electronicsbill+clithsbill;
		System.out.println(totalbill);
	}
public static void main(String[] args) {
	Methodscalling2 mc=new Methodscalling2();
	mc.totalbill();
	
}
}
