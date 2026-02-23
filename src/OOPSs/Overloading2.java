package OOPSs;
// if no of parameters same then data types different
// if no of parameters same and data types also same then order should be different. 

public class Overloading2 {
	
	public void m1(int id, String name) {
		System.out.println("integer value ::"+id+" string name ::"+name);
	}
	public void m1(String name, int id) {
		System.out.println("string name ::"+name+" integer value ::"+id);
	}
	public void m1(int H,boolean AmManognani){
		System.out.println("The value ::"+H+" the statment ::"+AmManognani);
	}
	public static void main(String[] args) {
		Overloading2 or2=new Overloading2();
		or2.m1(11, "SSSSS");
		or2.m1("MMMM", 10);
		or2.m1(12,true);
	}

}
