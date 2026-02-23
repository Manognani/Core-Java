package practice;

public class variablespractice {  // class 
	
	
	int id=10; //Instance variable inside class
	static int iid=100;// static variable
	public int m1() { // instance methods
		int id;
		// id=10;//local variables
		 //id=20;
		 System.out.println(id); 
		 System.out.println(this.id);
		  return id ;
	}
	
	

	public static void main(String[] args) { // we have to  access class we need main method. 
	variablespractice v=new variablespractice();// access instance variable create object.
	            v.m1();
	 // access static variable classname.variable name
	  System.out.println(variablespractice.iid);
	 
	     
	}
}


