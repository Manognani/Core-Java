package OOPSs;

public class NagaChaithnya extends Nagarjuna {
	@Override
	
	public void car() {
		System.out.println("Grand child car");
	}
	public void Restuarent() {
		System.out.println("Grand child Restuarent");
		
	}
	public static void main(String[] args) {
		NagaChaithnya n=new NagaChaithnya();
		n.car();
		n.Restuarent();
		n.Cycle();
		n.annapuranstudio();
		n.Land();
		n.car();
	}

}