package practice;

public class Savingsaccout extends Accountholder implements ATMservice,Onlineservice {
	int Intrestrate=4;
	
	
	public void intrestrate() {
	int	withintrest= balance*4/100; 
	
	}
public static void main(String[] args) {
	Savingsaccout sa=new Savingsaccout();
	              sa.intrestrate();
}
@Override
public void fundstransfer() {
	// TODO Auto-generated method stub
	
}
@Override
public void withdraw() {
	// TODO Auto-generated method stub
	
}
}
