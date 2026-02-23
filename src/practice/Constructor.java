package practice;

public class Constructor {
	int id;  //0
	String name; // NULL   default values.
	long salary; // 0
	
	public Constructor() {                        // zero parameters
		System.out.println("Constructor");
		
	}
	public Constructor(int Emid) {
		id=Emid;
	}
	System.out.println(" int arg Constructor");

}
