package Modifier1;

//import Modifier2.ClassC;
//import Modifier2.ClassD;

 public  class ClassA extends ClassC {
	protected  int id;
	 protected void m1() {
		 System.out.println("Method m1");
	 }
	  static void main(String[] args) {
		ClassA ca=new ClassA();
		System.out.println(ca.id);
		ca.m1();
		
		ClassB cb=new ClassB();
		System.out.println(cb.id);
		cb.m1();
		
		ClassC cc=new ClassC();
		System.out.println(cc.id);
		cc.m1();
		
		ClassD cd=new ClassD();
		System.out.println(cd.id);
		cd.m1();
	}
	 

}
 // Using "public Access modifier" to Access M&V from same pkgs with diff classes data and diff pkgs and diff classes.
// using this public access modifier create class,variables and methods.
// using this modifier we can access data anywhere in the project. 
// 