package Modifier1;

import Modifier2.ClassC;
import Modifier2.ClassD;
                                                                               
                                                                               
  class ClassB {
	protected  int id;
	  protected void m1() {
		 System.out.println("Method m1");
	 }
	 public static void main(String[] args) {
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
 //Access modifiers      Default access no access modifier. create default class,methods 
 // 1.Public                Access same class and same package.
 //2.Default
 //3.Private
 