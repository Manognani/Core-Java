package practice;

public class childclass extends parentclass {
	public void car() {
		System.out.println("child car");
	}
	public void books() {
		System.out.println("child books");
	}
	public void storeroom() {
		System.out.println("child storeroom");
	}
	public static void main(String[] args) {
		childclass c=new childclass();
		c.car();
		c.land();
		c.books();
		c.storeroom();
		c.house();
		
	}
}
