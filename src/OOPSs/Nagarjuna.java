package OOPSs;

public class Nagarjuna extends Nageswarao {
	
	
	public void Land() {
		System.out.println("Child land");
	}
//	@Override
	public void car() {
System.out.println("Child car");
	
	}

public static void main(String[] args) {
		Nagarjuna n=new Nagarjuna();
		n.car();
        n.Land();
		n.Cycle();
		n.annapuranstudio();
		n.Car();
	}

}

// In super class create an object to access super class data only, In subclass create an object to access both super and sub class data.