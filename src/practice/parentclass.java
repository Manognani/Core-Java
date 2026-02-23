package practice;

public class parentclass extends grandparent {
	public void land() {
		System.out.println("Parents land");
	}
public void house() {
	System.out.println("parent house");
}
public void car() {
	System.out.println("parent car");
}
public static void main(String[] args) {
	parentclass p=new parentclass();
	p.land();
	p.house();
	p.car();
	p.cycle();
}
}
