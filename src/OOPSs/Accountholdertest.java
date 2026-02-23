package OOPSs;

public class Accountholdertest {
	
	public static void main(String[] args) {
		
//Accountholder ah=new Accountholder("raju",122546,500,"SBIN002");
//System.out.println(ah.holdername+" "+ah.ccountnumber+" "+ah.balance+" "+ah.ifsc);

 Accountholder ah=new Accountholder();
 ah.setHoldername("Raju");
 ah.setAccountnumber(123456);
  ah.setBalance(1500);
  ah.setIfsc("12ADT");
  System.out.println(ah.getBalance());
  
 
	}
	
	
	
	

}
