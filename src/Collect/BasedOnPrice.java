package Collect;

import java.util.Comparator;

public class BasedOnPrice implements Comparator<Pedilite> {

	@Override
	public int compare(Pedilite o1, Pedilite o2) {
		return  o1.price.compareTo(o2.price); //  return (int) (o1.price-o2.price);
	}

}
