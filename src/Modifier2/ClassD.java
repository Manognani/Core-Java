package Modifier2;


  class ClassD {
	 int id;
	  void m1() {
		 System.out.println("Method m1");
	 }
	 public static void main(String[] args) {
		ClassD cd=new ClassD();
		System.out.println(cd.id);
		cd.m1();
		System.out.println(super.id);
	}

}
 // we can't create protected class, we can create variables and methods.
// we can access M&V with in the package of different classes.
// we can access M&V outside of the package with subclass. 
