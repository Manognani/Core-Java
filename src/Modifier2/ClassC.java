package Modifier2;

import Modifier1.ClassA;

  public class ClassC {
	protected int id;
	  protected void m1() {
		 System.out.println("Method m1");
	 }
	 public static void main(String[] args) {
		ClassC cc=new ClassC();
		System.out.println(cc.id);
		cc.m1();
		ClassA ca=new ClassA();
		System.out.println(ca.id);
		ca.m1();
		ClassD cd=new ClassD();
		System.out.println(cd.id);
		cd.m1();
	}

}
 // we can't create private class. create variables and methods.
// we can access with in the class only.