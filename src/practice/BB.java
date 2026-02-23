package practice;

public class BB extends AA {
	@Override
	public void m1() {
		System.out.println("child method m1");
	}
	@Override
	public void m2() {                  // private methods can't override
		System.out.println("child method m2");
	}
	@Override
	public final void m3() {                  // final methods can't override
		System.out.println("child method m3");
	}
	@Override                                  // static methods can't override
	public void m4() {
		System.out.println("child method m4");
	}

}
