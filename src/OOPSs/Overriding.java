package OOPSs;

public class Overriding {
	public void m1(int id) {
		System.out.println("The method m1 ::"+id);
	}
	public void m2(int id) {
		System.out.println("The method m2 ::"+id);
	}
public static void main(String[] args) {
	Overriding ov=new Overriding();
	ov.m1(10);
	ov.m2(50);
}

}
// In overriding,same method and same no.of parameters, with same data types but classes are different.
