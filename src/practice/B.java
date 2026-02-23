package practice;

public  class B extends A {   // final class A does not inherit. final keyword used to any class we can't modified the data
	String name="Hello";
	public void books() {
		System.out.println("child books");
	}
	public void car() {
		System.out.println("child car");
	}
	public void bag() {
		System.out.println("child bag");
	}
	public static void main(String[] args) {
		B b=new B();                  // create object for child class to access both parents and child data.
		System.out.println(b.name);   //  child and parent have same data 1st preference to child data
		b.books();
		b.car();
		b.bag();
		
		A a=new A();               // create parent object in child class access parent specific methods
		System.out.println(a.id);  
		a.car();
		a.gold();
		a.land();
		
		A a1=new B();          // create parent reference with child class object
		a.car();               //  only access parent methods and child methods.1 
		a.gold();
		a.books();
	}

}
