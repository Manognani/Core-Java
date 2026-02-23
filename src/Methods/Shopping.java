package Methods;

public class Shopping {
	int total;
	int billwithgst;
	int billwithtax;
	
	public int mobiles() {
		int realme=12000;
		int samsung=14000;
		total=realme+samsung;
		billwithtax=tax(total);
		billwithgst=gst(billwithtax);
		return billwithgst;
		
	}
	public int electronics() {
		int laptop=12000;
		int tv=15000;
		total=laptop+tv;
		billwithtax=tax(total);
	int	billwithgst=gst(billwithtax);
		return billwithgst;
	}
	
	public int cloths() {
		int dress=500;
		int shirt=800;
		total=dress+shirt;
		billwithtax=tax(total);
		int billwithgst=gst(billwithtax);
		return billwithgst;
		
		
		
	}
	public int tax (int bill) {
		int withtax=bill+1000;
		return withtax;
	}
	public int gst(int bill ) {
	   int withgst=bill+22;
	   return withgst;
	}
	public void totalbill() {
		int mobilebill=mobiles();
		System.out.println("mobilebill::"+mobilebill);
		int electronicsbill=electronics();
		System.out.println("electronics bill::"+electronicsbill);
		int finatotalbill=mobilebill+electronicsbill;
		System.out.println("final bill::"+finatotalbill);
	}
	public static void main(String[] args) {
		Shopping s=new Shopping();
		s.totalbill();
	}
	
	

}
