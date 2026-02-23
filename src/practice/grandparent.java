package practice;

public class grandparent {
	public void land() {
		System.out.println("grandparent land");
	}
	public void house() {
		System.out.println("grand parent house");
	}
	public void cycle() {
		System.out.println("grand parent cycle");
	}
public static void main(String[] args) {
	grandparent g=new grandparent();
	g.cycle();
	g.house();
	g.land();
}
}
