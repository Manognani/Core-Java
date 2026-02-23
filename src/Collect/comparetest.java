package Collect;

public class comparetest {
	public static void main(String[] args) {
		Integer a=10;
		Integer b=20;
		Integer c=10;
		System.out.println(a.compareTo(b));// less than -1
		System.out.println(b.compareTo(a));// 1 grater than 
		System.out.println(c.compareTo(a));//0 equal
	}

}
// all ojects classes are implemets with comparable.