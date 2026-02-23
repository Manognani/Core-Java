package Methods;

public class methodcalling {
	public int mobiles() {
		int realme=1200;
		int samsung=100;
	   int total=realme+samsung;
	  System.out.println("total mobiles bill ::"+total);
	   int billwithtax=tax(total);
	   System.out.println("mobile bill with tax ::"+billwithtax);
	   int billwithgst=gst(billwithtax);
	   System.out.println("mobile bill with gst ::"+billwithgst);
	  int totalmobilebill=billwithtax+billwithgst;
		return totalmobilebill;
	}
	public int electronics() {
	int	Tv=12;
	int Ac=10;
    int total=Tv+Ac;
    System.out.println("total electronics bill ::"+total);
    int billwithcgst=cgst(total);
    System.out.println("elctonics bill with cgst ::"+billwithcgst);
    int billwithsgst=sgst(billwithcgst);
    System.out.println("elctronics bill with sgst ::"+billwithsgst);
    int totalelectronicsbill=billwithcgst+billwithsgst;
    return totalelectronicsbill;
	}
	public int cloths() {
	int	dress=100;
	int shirt=200;
	int total=dress+shirt;
	System.out.println("total cloths bill ::"+total);
	return total;
	}
	public int tax(int bill) {
		int withtax=bill+1200;
		return withtax;
	}
	public int gst(int bill) {
		int withgst=bill+15;
		return withgst;
	}
		public int cgst(int bill) {
			int withcgst=bill+12;
			return withcgst;
	}
		public int sgst(int bill) {
			int withsgst=bill+50;
			return withsgst;
		}
	public void totalbill() {
		int totalmobilesbill = mobiles();
		 System.out.println("totalmobilesbill ::"+totalmobilesbill);
		int  totalelectronicsbill=electronics();
		System.out.println("totalelectronicsbill ::"+totalelectronicsbill);
		int totalclothsbill=cloths();
		System.out.println("totalclothsbill ::"+totalclothsbill);
		 int totalbill=totalmobilesbill+totalelectronicsbill+totalclothsbill;
		 System.out.println("total shopping bill ::"+totalbill);
	}
	
	
  public static void main(String[] args) {
	methodcalling m=new methodcalling();
	  m.totalbill();
}
}
