package practice;
     // method with parameters.

public class practicemethods {
	public void mparameters(String name,int amount) {
		System.out.println("name :: "+name+" amount ::"+amount);
	}
	
//*******************************************************************************
	//method without parameters.
	public void m1() {
		System.out.println("Mehtod one m1 .............");
		
	}
	public void m2() {
		System.out.println("Method two m2...............");
	}
	public void m3() {
		System.out.println("Method three m3.............");
	}
//************************************************************************************
	// with parameter without return value
	
	public void method1 (int id,String name,double salary) {
		 id=1;
		 name="Raja";
		 salary=1000;
		 System.out.println("id ::");
		 
		
	}
	public static void main(String[] args) {
		practicemethods p=new practicemethods();
		//p.mparameters("Manu",1000);
		//p.m1();
		//p.m2();
		//p.m3();
	}
}
